# Google Play Data Safety — तयारी मार्गदर्शक

अॅपची तपासलेली आवृत्ती: विकास शाखा `android-admob-banner-ump`  
Ad SDK: Google Mobile Ads Next-Gen `1.7.0`  
Consent SDK: Google UMP `4.0.0`

## कोडमधून दिसणारी अॅपची माहिती हाताळणी

- कर्मचारी प्रोफाइल, कॅल्क्युलेटर इनपुट, गणना इतिहास, भाषा आणि थीम Android च्या अॅप-खाजगी स्थानिक साठवणीत ठेवले जातात.
- गणना इतिहासात कमाल ३० नोंदी असतात.
- गणना निकाल वापरकर्त्याने स्पष्टपणे Share निवडल्यावर CSV म्हणून Android Sharesheet द्वारे निवडलेल्या अॅपकडे दिला जातो.
- अॅपच्या स्वतःच्या सर्व्हरकडे ही माहिती पाठवणारा कोड आढळला नाही.
- अॅपमध्ये Google Mobile Ads Next-Gen SDK आणि UMP वापरले जातात.

## AdMob SDK मुळे Data Safety मध्ये विचारात घ्यायचे डेटा प्रकार

Google च्या Next-Gen SDK च्या अधिकृत Data disclosure नुसार SDK आपोआप खालील माहिती गोळा व शेअर करू शकतो:

| Google Play डेटा प्रकार | SDK कडून नमूद उदाहरणे | मुख्य हेतू |
|---|---|---|
| Approximate location | IP पत्त्यावरून अंदाजे स्थान; वापरकर्त्याने परवानगी दिल्यास coarse location | जाहिरात, विश्लेषण, फसवणूक प्रतिबंध |
| App interactions | अॅप सुरू करणे, टॅप्स, जाहिरात/व्हिडिओ संवाद | जाहिरात, विश्लेषण |
| Diagnostics | क्रॅश, सुरू होण्याचा वेळ, hang rate, ऊर्जा वापर | निदान, कार्यक्षमता, फसवणूक प्रतिबंध |
| Device or other IDs | Android Advertising ID, App Set ID आणि लागू असल्यास इतर ओळखचिन्हे | जाहिरात, विश्लेषण, फसवणूक प्रतिबंध |

Google म्हणते की Next-Gen SDK द्वारे गोळा केलेला डेटा वाहतुकीदरम्यान TLS ने एन्क्रिप्ट केला जातो. जाहिरात ID संकलन पर्यायी आहे. अॅपच्या सध्याच्या Manifest मध्ये `ACCESS_COARSE_LOCATION` permission नाही; तरी IP पत्त्यावरून अंदाजे स्थान या SDK disclosure मध्ये समाविष्ट आहे.

## Play Console फॉर्म भरताना

ही माहिती अंतिम उत्तरांची जागा घेत नाही. Play Console मधील प्रत्येक प्रश्न अॅपच्या प्रत्यक्ष release bundle, SDK configuration, AdMob खाते सेटिंग्ज, वापरातील प्रदेश आणि Google च्या अद्ययावत SDK disclosure शी पडताळून भरा.

1. **Does your app collect or share any of the required user data types?** — AdMob SDK च्या स्वयंचलित संकलनामुळे होकार लागू होण्याची शक्यता आहे.
2. **Data types** — Approximate location, App interactions, Diagnostics, Device or other IDs यांची नोंद तपासा.
3. **Collected / shared** — Google च्या SDK disclosure नुसार डेटा collect आणि share होतो; प्रत्येक प्रकारासाठी Play Console मधील व्याख्या वापरा.
4. **Purposes** — Advertising or marketing, Analytics, Fraud prevention, security or compliance यापैकी लागू हेतू निवडा.
5. **Ephemeral processing / required / optional** — प्रत्येक डेटा प्रकारासाठी SDK आणि प्रत्यक्ष अंमलबजावणीची माहिती तपासल्याशिवाय निवडू नका.
6. **Data deletion** — स्थानिक अॅप डेटा वापरकर्ता Android सेटिंग्जमधून साफ करू शकतो किंवा अॅप uninstall करू शकतो. जाहिरात SDK च्या डेटासाठी Google ची प्रक्रिया/सेटिंग्ज लागू होतात.
7. **Encryption in transit** — Google च्या Next-Gen SDK disclosure नुसार SDK ने गोळा केलेला डेटा TLS ने एन्क्रिप्ट केला जातो. संपूर्ण अॅपमधील प्रत्येक डेटा प्रवाहासाठी स्वतंत्र खात्रीशिवाय व्यापक दावा करू नका.
8. **Account creation** — तपासलेल्या अॅपमध्ये खाते तयार करण्याची सुविधा दिसली नाही.

## महत्त्वाची मर्यादा

- कर्मचारी तपशील व गणना इतिहास हे डिव्हाइसवरील स्थानिक साठवणीत आहेत; Play च्या “collection” व्याख्येनुसार डिव्हाइसबाहेर पाठवले जात नसल्यास ते SDK संकलनासारखे घोषित करू नयेत.
- CSV वापरकर्त्याच्या कृतीने बाह्य शेअर अॅपकडे पाठवला जाऊ शकतो. हा वापरकर्त्याने सुरू केलेला शेअर आहे; त्याला अॅपच्या स्वतःच्या सर्व्हरवरील संकलन समजू नये.
- Google SDK च्या आवृत्त्या व disclosure बदलू शकतात. Release करताना पुन्हा तपासा.
- Data Safety घोषणा अॅपच्या Privacy Policy शी सुसंगत असावी.

## अधिकृत संदर्भ

- Google Next-Gen Mobile Ads SDK disclosure: https://developers.google.com/ad-manager/mobile-ads-sdk/android/next-gen/privacy/play-data-disclosure
- Google Play Data safety help: https://support.google.com/googleplay/android-developer/answer/10787469
- UMP SDK setup: https://developers.google.com/admob/android/privacy

अंतिम Data Safety उत्तरे अॅप प्रकाशकाने स्वतः पडताळून Play Console मध्ये सादर करावीत.