# Harbhajan Prajapati Girls Inter College – Android starter

## Included
- Native Android Java home screen
- School introduction, classes 9–12, exams/results information, contact section
- Admin login (initial local PIN: 2468; change immediately)
- Admin can add and view notices; notices are stored locally on the device

## Important limitations
This is a functional starter/prototype, not a production-ready school information system.
The Admin PIN and notices are stored only on the device. They do NOT sync to student phones.
Do not publish real student personal data, marks, phone numbers, or confidential notices in this local-only build.
Before public Play Store release, add a secure backend (Firebase or equivalent), real admin authentication,
role-based access, privacy policy, data deletion process, content verification, app icon, screenshots,
and signed Android App Bundle (AAB). Test on real devices.

## Build
Open this folder in Android Studio on a computer, allow Gradle sync, then Build > Generate Signed Bundle / APK.
For Google Play, create a signed Android App Bundle (AAB) and upload it in Play Console.
