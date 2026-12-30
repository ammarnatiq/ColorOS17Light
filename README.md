# ColorOS 17 Light Icon Pack (source project)

This Android Studio project packages the supplied 76 PNG assets and an initial appfilter.xml.
It is a starter compatibility build, not a verified APK for NextOS Launcher.

## Build
Open this folder in Android Studio, allow Gradle sync, then Build > Build Bundle(s) / APK(s) > Build APK(s).

## Important
- Package name: dev.atar.coloros17light
- The project includes common Nova/ADW/Apex-style theme intent filters.
- NextOS detection and appfilter parsing are not verified. If NextOS lists the pack but does not apply icons,
  it may require a different theme intent or metadata format.
- The appfilter mappings are initial guesses for common Android/Transsion packages. Exact app package/activity
  names from the phone are needed for complete coverage.
- The original PNGs are preserved. Duplicate image files are deduplicated in mapping references where possible.
