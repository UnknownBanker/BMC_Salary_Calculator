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
import com.google.android.gms.ads.AdListener
import com.google.android.gms.ads.AdRequest
import com.google.android.gms.ads.AdSize
import com.google.android.gms.ads.AdView
import com.google.android.gms.ads.LoadAdError
import com.google.android.gms.ads.MobileAds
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
        Log.i(TAG, "Requesting UMP consent information")

        consentInformation.requestConsentInfoUpdate(
            activity,
            requestParameters,
            {
                Log.i(
                    TAG,
                    "Consent info updated: canRequestAds=${consentInformation.canRequestAds()}, " +
                        "privacyOptions=${consentInformation.privacyOptionsRequirementStatus}"
                )
                updatePrivacyOptionsState(consentInformation)
                UserMessagingPlatform.loadAndShowConsentFormIfRequired(activity) { formError ->
                    if (formError != null) {
                        Log.w(TAG, "Consent form failed: $formError")
                    } else {
                        Log.i(TAG, "Consent form flow completed")
                    }
                    updatePrivacyOptionsState(consentInformation)
                    Log.i(TAG, "Consent after form: canRequestAds=${consentInformation.canRequestAds()}")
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
        if (!consentInformation.canRequestAds()) {
            Log.w(TAG, "Mobile Ads initialization skipped: UMP does not allow ad requests")
            return
        }
        if (!initializationStarted.compareAndSet(false, true)) {
            Log.d(TAG, "Mobile Ads initialization already started")
            return
        }

        Log.i(TAG, "Starting Legacy Google Mobile Ads initialization on background thread")
        Thread {
            try {
                MobileAds.initialize(activity) { initializationStatus ->
                    Log.i(
                        TAG,
                        "Legacy Google Mobile Ads initialization completed: $initializationStatus"
                    )
                    Handler(Looper.getMainLooper()).post {
                        AdMobRuntime.markInitialized()
                    }
                }
            } catch (error: Exception) {
                initializationStarted.set(false)
                Log.e(TAG, "Legacy Google Mobile Ads initialization failed", error)
            }
        }.start()
    }
}

@Composable
internal fun AdMobBanner(modifier: Modifier = Modifier) {
    if (LocalInspectionMode.current) return
    if (!AdMobRuntime.isInitialized) {
        LaunchedEffect(Unit) {
            Log.d("AdMobBanner", "Banner waiting for Legacy Mobile Ads initialization")
        }
        return
    }

    val context = LocalContext.current
    val activity = context.findActivity() ?: run {
        Log.w("AdMobBanner", "Banner skipped: no Activity found in Compose context")
        return
    }
    val configuration = LocalConfiguration.current

    BoxWithConstraints(modifier = modifier.fillMaxWidth()) {
        val adWidthDp = maxWidth.value.toInt().coerceAtLeast(1)
        val adView = remember(activity, adWidthDp, configuration.orientation) {
            Log.d("AdMobBanner", "Creating Legacy banner AdView")
            AdView(activity).apply {
                adUnitId = AdMobConfig.TEST_BANNER_AD_UNIT_ID
                setAdSize(AdSize.getLargeAnchoredAdaptiveBannerAdSize(activity, adWidthDp))
                adListener = object : AdListener() {
                    override fun onAdLoaded() {
                        Log.i("AdMobBanner", "Test banner loaded successfully")
                    }

                    override fun onAdFailedToLoad(error: LoadAdError) {
                        Log.e("AdMobBanner", "Test banner failed to load: $error")
                    }
                }
            }
        }

        LaunchedEffect(adView) {
            Log.i(TAG_BANNER, "Loading Legacy test banner: widthDp=$adWidthDp")
            adView.loadAd(AdRequest.Builder().build())
        }

        AndroidView(
            factory = { adView },
            modifier = Modifier.wrapContentSize()
        )

        DisposableEffect(adView) {
            onDispose {
                adView.destroy()
            }
        }
    }
}

private const val TAG_BANNER = "AdMobBanner"

private tailrec fun Context.findActivity(): Activity? = when (this) {
    is Activity -> this
    is ContextWrapper -> baseContext.findActivity()
    else -> null
}
