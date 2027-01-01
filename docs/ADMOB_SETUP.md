# AdMob Integration / अॅडमॉब एकत्रीकरण

## SDK versions / SDK आवृत्त्या

The app uses Google's Next-Gen Mobile Ads SDK and UMP consent SDK:
- Google Mobile Ads Next-Gen SDK: `com.google.android.libraries.ads.mobile.sdk:ads-mobile-sdk:1.7.0`
- Google User Messaging Platform (UMP): `com.google.android.ump:user-messaging-platform:4.0.0`

अॅपमध्ये Google चे Next-Gen Mobile Ads SDK आणि UMP संमती SDK वापरले आहेत:
- Google Mobile Ads Next-Gen SDK: `com.google.android.libraries.ads.mobile.sdk:ads-mobile-sdk:1.7.0`
- Google User Messaging Platform (UMP): `com.google.android.ump:user-messaging-platform:4.0.0`

## Development configuration / विकासासाठीची मांडणी

The app currently uses Google's official Next-Gen test identifiers only:
- Test AdMob App ID: `ca-app-pub-3940256099942544~3347511713`
- Test adaptive banner ad unit ID: `ca-app-pub-3940256099942544/9214589741`

अॅपमध्ये सध्या Google चे अधिकृत Next-Gen टेस्ट आयडीच वापरले आहेत:
- टेस्ट AdMob App ID: `ca-app-pub-3940256099942544~3347511713`
- टेस्ट Adaptive Banner Ad Unit ID: `ca-app-pub-3940256099942544/9214589741`

## Placement / जाहिरातीचे स्थान

Exactly one adaptive banner is placed inside the employee profile tile, immediately below its divider. No ads are placed on calculator screens, history, settings, or other tiles.

कर्मचारी माहितीच्या टाइलमध्ये डिव्हायडरच्या लगेच खाली फक्त एक Adaptive Banner आहे. कॅल्क्युलेटर, इतिहास, सेटिंग्ज किंवा इतर टाइलमध्ये जाहिरात नाही.

## Consent / संमती

UMP consent information is refreshed at every app launch. Required consent forms are shown before the Next-Gen Mobile Ads SDK is initialized. If UMP requires a privacy-options entry point, it appears in More > Settings.

प्रत्येक अॅप सुरू होताना UMP संमती माहिती अद्ययावत केली जाते. आवश्यक संमती फॉर्म पूर्ण झाल्यानंतरच Next-Gen Mobile Ads SDK सुरू होतो. UMP ने Privacy Options पर्याय आवश्यक ठरवल्यास तो अधिक > सेटिंग्जमध्ये दिसतो.

## Before production release / प्रत्यक्ष प्रकाशनापूर्वी

1. Register the app in AdMob and replace the sample App ID in `app/src/main/AndroidManifest.xml` and `AdMobConfig.TEST_APP_ID`.
2. Replace `AdMobConfig.TEST_BANNER_AD_UNIT_ID` with the production banner ad unit ID.
3. Verify the published privacy messages in AdMob Privacy & messaging.
4. Keep test IDs during development and device testing. Never click live ads while testing.
5. Run unit tests and a signed release build after replacing the IDs.

1. AdMob मध्ये अॅप नोंदवून `app/src/main/AndroidManifest.xml` आणि `AdMobConfig.TEST_APP_ID` मधील नमुना App ID बदला.
2. `AdMobConfig.TEST_BANNER_AD_UNIT_ID` मध्ये प्रत्यक्ष Banner Ad Unit ID भरा.
3. AdMob मधील Privacy & messaging विभागात आवश्यक संदेश प्रकाशित असल्याची खात्री करा.
4. विकास व डिव्हाइस चाचणीदरम्यान टेस्ट आयडीच ठेवा. चाचणी करताना Live जाहिरातींवर क्लिक करू नका.
5. आयडी बदलल्यानंतर Unit Tests आणि Signed Release Build तपासा.

## Ad formats / जाहिरात प्रकार

Only one adaptive banner is implemented in this phase. Interstitial, Native, and Rewarded ads are not implemented.

या टप्प्यात फक्त एक Adaptive Banner वापरला आहे. Interstitial, Native आणि Rewarded जाहिराती समाविष्ट केलेल्या नाहीत.
