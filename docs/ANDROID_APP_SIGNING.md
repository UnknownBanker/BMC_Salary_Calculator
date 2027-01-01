# Android App Signing / अँड्रॉइड अ‍ॅप साइनिंग

## English

### Current setup
- Debug builds continue to use the Android Gradle Plugin's automatically generated debug key.
- Release builds require an explicitly configured upload/release keystore.
- A release build fails early when any signing value is missing.
- Never commit a keystore, passwords, or signing property files.
- The manual Debug APK workflow remains unchanged and does not need signing secrets.
- A separate manual workflow builds a signed Android App Bundle (AAB), not an APK: `.github/workflows/release-aab.yml`.

### Create the upload keystore locally
Run this on your trusted computer. Keep the generated file outside the repository.

Windows PowerShell:

```powershell
New-Item -ItemType Directory -Force "$HOME\BMC-Signing" | Out-Null
Set-Location "$HOME\BMC-Signing"
keytool -genkeypair -v -keystore bmc-upload-key.jks -alias bmc-upload -keyalg RSA -keysize 4096 -validity 10000
```

Linux/macOS:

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

### GitHub Actions secrets
The manual signed AAB workflow expects these repository Actions secrets:

- `ANDROID_UPLOAD_KEYSTORE_BASE64`
- `ANDROID_UPLOAD_KEYSTORE_PASSWORD`
- `ANDROID_UPLOAD_KEY_ALIAS`
- `ANDROID_UPLOAD_KEY_PASSWORD`

For Windows PowerShell, convert the JKS file to a single-line Base64 value with:

```powershell
[Convert]::ToBase64String([IO.File]::ReadAllBytes("$HOME\BMC-Signing\bmc-upload-key.jks")) | Set-Clipboard
```

Paste that value directly into the `ANDROID_UPLOAD_KEYSTORE_BASE64` GitHub secret. Add the three password/alias values to their matching secrets. Never paste secret values into chat or commit them to the repository.

The release workflow decodes the keystore into the temporary GitHub runner directory, uses the four values only for the signed AAB build, and removes the temporary keystore afterward. It runs only when manually triggered.

## मराठी

### सध्याची व्यवस्था
- Debug आवृत्ती Android Gradle Plugin च्या आपोआप तयार होणाऱ्या debug key नेच साइन होईल.
- Release आवृत्तीसाठी स्वतंत्र upload/release keystore आवश्यक आहे.
- साइनिंगची कोणतीही आवश्यक माहिती नसल्यास Release build सुरुवातीलाच थांबेल.
- Keystore, पासवर्ड किंवा साइनिंग प्रॉपर्टी फाइल GitHub वर अपलोड करू नका.
- सध्याचा मॅन्युअल Debug APK workflow बदललेला नाही; त्यासाठी साइनिंग Secrets लागत नाहीत.
- स्वतंत्र मॅन्युअल workflow साइन केलेली Android App Bundle (AAB) तयार करतो; APK नाही: `.github/workflows/release-aab.yml`.

### संगणकावर Keystore तयार करा
विश्वासार्ह आणि सुरक्षित संगणकावर खालील PowerShell कमांड चालवा. तयार झालेली फाइल रिपॉझिटरीच्या बाहेर ठेवा.

```powershell
New-Item -ItemType Directory -Force "$HOME\BMC-Signing" | Out-Null
Set-Location "$HOME\BMC-Signing"
keytool -genkeypair -v -keystore bmc-upload-key.jks -alias bmc-upload -keyalg RSA -keysize 4096 -validity 10000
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
मॅन्युअल signed AAB workflow साठी Repository Actions Secrets मध्ये ही नावे वापरली जातील:

- `ANDROID_UPLOAD_KEYSTORE_BASE64`
- `ANDROID_UPLOAD_KEYSTORE_PASSWORD`
- `ANDROID_UPLOAD_KEY_ALIAS`
- `ANDROID_UPLOAD_KEY_PASSWORD`

Windows PowerShell मध्ये JKS फाइलचे एका ओळीतील Base64 मूल्य तयार करण्यासाठी:

```powershell
[Convert]::ToBase64String([IO.File]::ReadAllBytes("$HOME\BMC-Signing\bmc-upload-key.jks")) | Set-Clipboard
```

कॉपी केलेले मूल्य थेट `ANDROID_UPLOAD_KEYSTORE_BASE64` GitHub Secret मध्ये पेस्ट करा. उर्वरित तीन पासवर्ड/alias मूल्ये त्यांच्या संबंधित Secrets मध्ये भरा. कोणतेही Secret मूल्य चॅटमध्ये पाठवू नका किंवा रिपॉझिटरीमध्ये commit करू नका.

Release workflow keystore GitHub runner च्या तात्पुरत्या फोल्डरमध्ये decode करतो, signed AAB तयार करण्यापुरते चारही मूल्ये वापरतो आणि त्यानंतर तात्पुरती keystore फाइल हटवतो. हा workflow फक्त मॅन्युअली सुरू करता येतो.
