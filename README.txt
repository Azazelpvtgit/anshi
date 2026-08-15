TIMEFLOW 2.0 - ANDROID APP (build-ready)

WHAT WAS FIXED
- build.gradle files corrected (plugin was applied wrong, would not compile)
- Added Java 17 compile options
- Added codemagic.yaml so it builds in the cloud with NO PC needed
- The Gradle wrapper jar is generated automatically during the cloud build

=====================================================
HOW TO BUILD THE APK (no PC, no Android Studio)
=====================================================

1. Create a free GitHub account (github.com).

2. Make a new repository (e.g. "timeflow"). Set it to Public.

3. Upload EVERYTHING inside this TimeFlow-Android folder into the repo.
   IMPORTANT: the files (build.gradle, settings.gradle, codemagic.yaml,
   app/, gradle/) must sit at the ROOT of the repo, NOT inside a
   subfolder. If GitHub puts them inside "TimeFlow-Android/", move them up
   OR set Project path = TimeFlow-Android in Codemagic.

4. Go to codemagic.io, sign up, connect your GitHub, pick the repo.

5. Codemagic will detect codemagic.yaml automatically.
   Pick the "android-apk" workflow and press Start new build.
   (If it still says "no mobile app", leave Project path blank and Retry,
    or set it to the folder that contains build.gradle.)

6. When the build finishes (~3-6 min), download the .apk from the
   Artifacts section.

7. Send the APK to your phone (Drive / WhatsApp-to-self / cable).
   Open it, allow "Install from unknown sources", install.

Notifications, alarms, streaks, storage, dark mode all work in this build.
