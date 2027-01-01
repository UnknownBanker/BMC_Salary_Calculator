# AdMob Integration / अॅडमॉब एकत्रीकरण

## Development configuration / विकासासाठीची मांडणी

The app currently uses Google's official test identifiers only:
- Test AdMob App ID: `ca-app-pub-3940256099942544~3347511713`
- Test adaptive banner unit ID: `ca-app-pub-3940256099942544/9214589741`

अॅपमध्ये सध्या Google चे अधिकृत टेस्ट आयडीच वापरले आहेत:
- टेस्ट AdMob App ID: `ca-app-pub-3940256099942544~3347511713`
- टेस्ट Adaptive Banner Unit ID: `ca-app-pub-3940256099942544/9214589741`

## Placement / जाहिरातीचे स्थान

Exactly one adaptive banner is placed inside the employee profile tile, immediately below its divider. No ads are placed on calculator screens, history, settings, or other tiles.

कर्मचारी माहितीच्या टाइलमध्ये डिव्हायडरच्या लगेच खाली फक्त एक Adaptive Banner आहे. कॅल्क्युलेटर, इतिहास, सेटिंग्ज किंवा इतर टाइलमध्ये जाहिरात नाही.

## Consent / संमती

UMP consent information is refreshed at every app launch. Required consent forms are shown before the Mobile Ads SDK is initialized. If UMP requires a privacy-options entry point, it appears in More > Settings.

प्रत्येक अॅप सुरू होताना UMP संमती माहिती अद्ययावत केली जाते. आवश्यक संमती फॉर्म पूर्ण झाल्यानंतरच Mobile Ads SDK सुरू होतो. UMP ने Privacy Options पर्याय आवश्यक ठरवल्यास तो अधिक > सेटिंग्जमध्ये दिसतो.

## Before production release / प्रत्यक्ष प्रकाशनापूर्वी

1. Register the app in AdMob and replace the sample App ID in `app/src/main/AndroidManifest.xml` and `AdMobConfig.TEST_APP_ID`.
2. Create a banner ad unit and replace `AdMobConfig.TEST_BANNER_AD_UNIT_ID`.
3. Verify the published privacy messages in AdMob Privacy & messaging.
4. Keep test IDs during development and device testing. Never click live ads while testing.
5. Run unit tests and a signed release build after replacing the IDs.

1. AdMob मध्ये अॅप नोंदवून `app/src/main/AndroidManifest.xml` आणि `AdMobConfig.TEST_APP_ID` मधील नमुना App ID बदला.
2. Banner Ad Unit तयार करून `AdMobConfig.TEST_BANNER_AD_UNIT_ID` बदला.
3. AdMob मधील Privacy & messaging विभागात आवश्यक संदेश प्रकाशित असल्याची खात्री करा.
4. विकास व डिव्हाइस चाचणीदरम्यान टेस्ट आयडीच ठेवा. चाचणी करताना Live जाहिरातींवर क्लिक करू नका.
5. आयडी बदलल्यानंतर Unit Tests आणि Signed Release Build तपासा.

## SDK versions / SDK आवृत्त्या

- Google Mobile Ads Next-Gen SDK: `1.7.0`
- Google User Messaging Platform SDK: `4.0.0`

Interstitial and Rewarded ads are intentionally not implemented in this phase.

या टप्प्यात Interstitial आणि Rewarded जाहिराती मुद्दाम समाविष्ट केलेल्या नाहीत.
