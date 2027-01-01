package `in`.bmcsalary.calculator

import android.app.Activity
import android.content.Context
import android.content.ContextWrapper
import android.os.Handler
import android.os.Looper
import android.util.Log
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.viewinterop.AndroidView
import com.google.android.libraries.ads.mobile.sdk.MobileAds
import com.google.android.libraries.ads.mobile.sdk.banner.AdSize
import com.google.android.libraries.ads.mobile.sdk.banner.AdView
import com.google.android.libraries.ads.mobile.sdk.banner.BannerAd
import com.google.android.libraries.ads.mobile.sdk.banner.BannerAdRequest
import com.google.android.libraries.ads.mobile.sdk.common.AdLoadCallback
import com.google.android.libraries.ads.mobile.sdk.common.LoadAdError
import com.google.android.libraries.ads.mobile.sdk.initialization.InitializationConfig
import com.google.android.ump.ConsentInformation
import com.google.android.ump.ConsentRequestParameters
import com.google.android.ump.UserMessagingPlatform
import java.util.concurrent.atomic.AtomicBoolean

/**
 * AdMob remains in test mode until the publisher supplies their production App ID
 * and banner ad-unit ID. Never replace these with live IDs during development.
 */
internal object AdMobConfig {
    const val TEST_APP_ID = "ca-app-pub-3940256099942544~3347511713"
    const val TEST_BANNER_AD_UNIT_ID = "ca-app-pub-3940256099942544/9214589741"
}

internal object AdMobRuntime {
    var isInitialized by mutableStateOf(false)
        private set

    var privacyOptionsRequired by mutableStateOf(false)
        private set

    internal fun updatePrivacyOptionsRequired(required: Boolean) {
        privacyOptionsRequired = required
    }

    internal fun markInitialized() {
        isInitialized = true
    }
}

internal object AdMobConsentManager {
    private const val TAG = "AdMobConsent"
    private val initializationStarted = AtomicBoolean(false)

    fun requestConsentAndInitialize(activity: Activity) {
        val consentInformation = UserMessagingPlatform.getConsentInformation(activity)
        val requestParameters = ConsentRequestParameters.Builder().build()

        consentInformation.requestConsentInfoUpdate(
            activity,
            requestParameters,
            {
                updatePrivacyOptionsState(consentInformation)
                UserMessagingPlatform.loadAndShowConsentFormIfRequired(activity) {
                    updatePrivacyOptionsState(consentInformation)
                    initializeIfAllowed(activity, consentInformation)
                }
            },
            { error ->
                Log.w(TAG, "Consent information update failed: $error")
                updatePrivacyOptionsState(consentInformation)
                initializeIfAllowed(activity, consentInformation)
            }
        )
    }

    fun showPrivacyOptions(context: Context) {
        val activity = context.findActivity() ?: return
        UserMessagingPlatform.showPrivacyOptionsForm(activity) { formError ->
            if (formError != null) {
                Log.w(TAG, "Privacy options form failed: $formError")
            }
            val consentInformation = UserMessagingPlatform.getConsentInformation(activity)
            updatePrivacyOptionsState(consentInformation)
        }
    }

    private fun updatePrivacyOptionsState(consentInformation: ConsentInformation) {
        AdMobRuntime.updatePrivacyOptionsRequired(
            consentInformation.privacyOptionsRequirementStatus ==
                ConsentInformation.PrivacyOptionsRequirementStatus.REQUIRED
        )
    }

    private fun initializeIfAllowed(
        activity: Activity,
        consentInformation: ConsentInformation
    ) {
        if (!consentInformation.canRequestAds() || !initializationStarted.compareAndSet(false, true)) {
            return
        }

        Thread {
            try {
                MobileAds.initialize(
                    activity,
                    InitializationConfig.Builder(AdMobConfig.TEST_APP_ID).build()
                ) {
                    Handler(Looper.getMainLooper()).post {
                        AdMobRuntime.markInitialized()
                    }
                }
            } catch (error: Exception) {
                initializationStarted.set(false)
                Log.e(TAG, "Google Mobile Ads initialization failed", error)
            }
        }.start()
    }
}

@Composable
internal fun AdMobBanner(modifier: Modifier = Modifier) {
    if (!AdMobRuntime.isInitialized || LocalInspectionMode.current) return

    val context = LocalContext.current
    val activity = context.findActivity() ?: run {
        Log.w("AdMobBanner", "Banner skipped: no Activity found in Compose context")
        return
    }
    val configuration = LocalConfiguration.current
    val adView = remember(activity) { AdView(activity) }

    BoxWithConstraints(modifier = modifier.fillMaxWidth()) {
        val adWidthDp = maxWidth.value.toInt().coerceAtLeast(1)
        val adSize = remember(activity, adWidthDp, configuration.orientation) {
            AdSize.getLargeAnchoredAdaptiveBannerAdSize(activity, adWidthDp)
        }

        LaunchedEffect(adView, adSize) {
            val request = BannerAdRequest.Builder(
                AdMobConfig.TEST_BANNER_AD_UNIT_ID,
                adSize
            ).build()
            adView.loadAd(
                request,
                object : AdLoadCallback<BannerAd> {
                    override fun onAdLoaded(ad: BannerAd) {
                        Log.d("AdMobBanner", "Test banner loaded")
                    }

                    override fun onAdFailedToLoad(adError: LoadAdError) {
                        Log.w("AdMobBanner", "Test banner failed to load: $adError")
                    }
                }
            )
        }

        AndroidView(
            factory = { adView },
            modifier = Modifier.wrapContentSize()
        )
    }

    DisposableEffect(adView) {
        onDispose { adView.destroy() }
    }
}


private tailrec fun Context.findActivity(): Activity? = when (this) {
    is Activity -> this
    is ContextWrapper -> baseContext.findActivity()
    else -> null
}
