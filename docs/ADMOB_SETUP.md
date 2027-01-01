# AdMob Integration / अॅडमॉब एकत्रीकरण

## SDK versions / SDK आवृत्त्या

The app uses Google's Next-Gen Mobile Ads SDK and UMP consent SDK:
- Google Mobile Ads Next-Gen SDK: `com.google.android.libraries.ads.mobile.sdk:ads-mobile-sdk:1.7.0`
- Google User Messaging Platform (UMP): `com.google.android.ump:user-messaging-platform:4.0.0`

अॅपमध्ये Google चे Next-Gen Mobile Ads SDK आणि UMP संमती SDK वापरले आहेत:
- Google Mobile Ads Next-Gen SDK: `com.google.android.libraries.ads.mobile.sdk:ads-mobile-sdk:1.7.0`
- Google User Messaging Platform (UMP): `com.google.android.ump:user-messaging-platform:4.0.0`

## Production configuration / प्रत्यक्ष वापरासाठीची मांडणी

The production AdMob identifiers supplied by the publisher are configured:
- AdMob App ID: `ca-app-pub-2973661833826220~6306228202`
- Adaptive Banner Ad Unit ID: `ca-app-pub-2973661833826220/3703582768`

प्रकाशकाने दिलेले प्रत्यक्ष AdMob आयडी सेट केले आहेत:
- AdMob App ID: `ca-app-pub-2973661833826220~6306228202`
- Adaptive Banner Ad Unit ID: `ca-app-pub-2973661833826220/3703582768`

The Native Advanced ad unit is intentionally not used. Production ads must never be clicked during development or testing.

Native Advanced जाहिरात आयडी जाणीवपूर्वक वापरलेला नाही. विकास किंवा चाचणीदरम्यान प्रत्यक्ष जाहिरातींवर कधीही क्लिक करू नये.

## Placement / जाहिरातीचे स्थान

Exactly one adaptive banner is placed inside the employee profile tile, immediately below its divider. No ads are placed on calculator screens, history, settings, or other tiles.

कर्मचारी माहितीच्या टाइलमध्ये डिव्हायडरच्या लगेच खाली फक्त एक Adaptive Banner आहे. कॅल्क्युलेटर, इतिहास, सेटिंग्ज किंवा इतर टाइलमध्ये जाहिरात नाही.

## Consent / संमती

UMP consent information is refreshed at every app launch. Required consent forms are shown before the Next-Gen Mobile Ads SDK is initialized. If UMP requires a privacy-options entry point, it appears in More > Settings.

प्रत्येक अॅप सुरू होताना UMP संमती माहिती अद्ययावत केली जाते. आवश्यक संमती फॉर्म पूर्ण झाल्यानंतरच Next-Gen Mobile Ads SDK सुरू होतो. UMP ने Privacy Options पर्याय आवश्यक ठरवल्यास तो अधिक > सेटिंग्जमध्ये दिसतो.

## Release verification / प्रकाशनापूर्वीची पडताळणी

1. Confirm the app and banner unit are active in the AdMob account.
2. Verify the published privacy messages in AdMob Privacy & messaging.
3. Run unit tests and verify a signed release build. Do not click production ads during testing.

1. AdMob खात्यात अॅप आणि Banner Ad Unit सक्रिय असल्याची खात्री करा.
2. AdMob मधील Privacy & messaging विभागात आवश्यक संदेश प्रकाशित असल्याची खात्री करा.
3. Unit Tests आणि Signed Release Build तपासा. चाचणीदरम्यान प्रत्यक्ष जाहिरातींवर क्लिक करू नका.

## Ad formats / जाहिरात प्रकार

Only one adaptive banner is implemented in this phase. Interstitial, Native, and Rewarded ads are not implemented.

या टप्प्यात फक्त एक Adaptive Banner वापरला आहे. Interstitial, Native आणि Rewarded जाहिराती समाविष्ट केलेल्या नाहीत.
