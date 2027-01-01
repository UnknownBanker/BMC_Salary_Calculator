# Android App Signing / अँड्रॉइड अ‍ॅप साइनिंग

## English

### Current setup
- Debug builds continue to use the Android Gradle Plugin's automatically generated debug key.
- Release builds require an explicitly configured upload/release keystore.
- A release build fails early when any signing value is missing.
- Never commit a keystore, passwords, or signing property files.
- The manual Debug APK workflow remains unchanged and does not need signing secrets.

### Create the upload keystore locally
Run this on your trusted computer. Keep the generated file outside the repository.

```bash
keytool -genkeypair -v \
  -keystore bmc-upload-key.jks \
  -alias bmc-upload \
  -keyalg RSA -keysize 4096 -validity 10000
```

Back up the keystore securely. Losing the key may prevent updates to an app distributed outside a managed app-signing service.

### Local release build configuration
Set these environment variables in your local build environment:

- `BMC_RELEASE_STORE_FILE`: absolute path to the JKS file
- `BMC_RELEASE_STORE_PASSWORD`: keystore password
- `BMC_RELEASE_KEY_ALIAS`: key alias
- `BMC_RELEASE_KEY_PASSWORD`: key password

Then run `gradle :app:assembleRelease` or `gradle :app:bundleRelease`.

### GitHub Actions secret names
When a dedicated manual release workflow is introduced, configure these repository Actions secrets:

- `ANDROID_UPLOAD_KEYSTORE_BASE64`
- `ANDROID_UPLOAD_KEYSTORE_PASSWORD`
- `ANDROID_UPLOAD_KEY_ALIAS`
- `ANDROID_UPLOAD_KEY_PASSWORD`

The workflow must decode the Base64 keystore into a temporary runner file, map the values to the four `BMC_RELEASE_*` environment variables, and delete the temporary file after the build. Do not add these secrets until that workflow is implemented and the local keystore has been created.

## मराठी

### सध्याची व्यवस्था
- Debug आवृत्ती Android Gradle Plugin च्या आपोआप तयार होणाऱ्या debug key नेच साइन होईल.
- Release आवृत्तीसाठी स्वतंत्र upload/release keystore आवश्यक आहे.
- साइनिंगची कोणतीही आवश्यक माहिती नसल्यास Release build सुरुवातीलाच थांबेल.
- Keystore, पासवर्ड किंवा साइनिंग प्रॉपर्टी फाइल GitHub वर अपलोड करू नका.
- सध्याचा मॅन्युअल Debug APK workflow बदललेला नाही; त्यासाठी साइनिंग Secrets लागत नाहीत.

### संगणकावर Keystore तयार करा
विश्वासार्ह आणि सुरक्षित संगणकावर खालील कमांड चालवा. तयार झालेली फाइल रिपॉझिटरीच्या बाहेर ठेवा.

```bash
keytool -genkeypair -v \
  -keystore bmc-upload-key.jks \
  -alias bmc-upload \
  -keyalg RSA -keysize 4096 -validity 10000
```

Keystore च्या सुरक्षित बॅकअप प्रती ठेवा. ही key हरवल्यास बाहेरील वितरणासाठी अ‍ॅपचे पुढील अपडेट करणे अडचणीचे होऊ शकते.

### स्थानिक Release build साठी
स्थानिक build environment मध्ये पुढील environment variables सेट करा:

- `BMC_RELEASE_STORE_FILE`: JKS फाइलचा पूर्ण path
- `BMC_RELEASE_STORE_PASSWORD`: keystore पासवर्ड
- `BMC_RELEASE_KEY_ALIAS`: key alias
- `BMC_RELEASE_KEY_PASSWORD`: key पासवर्ड

त्यानंतर `gradle :app:assembleRelease` किंवा `gradle :app:bundleRelease` चालवा.

### GitHub Actions Secrets
स्वतंत्र मॅन्युअल Release workflow तयार झाल्यानंतरच Repository Actions Secrets मध्ये ही नावे जोडा:

- `ANDROID_UPLOAD_KEYSTORE_BASE64`
- `ANDROID_UPLOAD_KEYSTORE_PASSWORD`
- `ANDROID_UPLOAD_KEY_ALIAS`
- `ANDROID_UPLOAD_KEY_PASSWORD`

Workflow ने Base64 keystore तात्पुरत्या runner फाइलमध्ये decode करावी, चारही मूल्ये `BMC_RELEASE_*` environment variables शी जोडावीत आणि build नंतर तात्पुरती फाइल हटवावी. तो workflow तयार होईपर्यंत आणि स्थानिक keystore तयार होईपर्यंत ही Secrets जोडू नका.
