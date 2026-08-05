# Walkthrough - Fixed Nested Scrollable Components Crash

I have fixed the `java.lang.IllegalStateException` caused by nested scrollable components. The issue occurred because individual screen composables were using `Modifier.verticalScroll` while being hosted inside a `LazyColumn` in `App.kt`.

## Changes Made

### Removed Redundant Scrolling

I removed `Modifier.verticalScroll(rememberScrollState())` from the main `Column` in the following files:

- [HomeScreen.kt](file:///C:/Users/barbu/Desktop/Projects/App dev/Site Asociatie/Aso-Irobo-IT-SiteSource/composeApp/src/commonMain/kotlin/org/asoiroboit/project/screens/HomeScreen.kt)
- [AboutUs.kt](file:///C:/Users/barbu/Desktop/Projects/App dev/Site Asociatie/Aso-Irobo-IT-SiteSource/composeApp/src/commonMain/kotlin/org/asoiroboit/project/screens/AboutUs.kt)
- [EventsAndAnnouncements.kt](file:///C:/Users/barbu/Desktop/Projects/App dev/Site Asociatie/Aso-Irobo-IT-SiteSource/composeApp/src/commonMain/kotlin/org/asoiroboit/project/screens/EventsAndAnnouncements.kt)
- [FLL.kt](file:///C:/Users/barbu/Desktop/Projects/App dev/Site Asociatie/Aso-Irobo-IT-SiteSource/composeApp/src/commonMain/kotlin/org/asoiroboit/project/screens/FLL.kt)
- [FTC.kt](file:///C:/Users/barbu/Desktop/Projects/App dev/Site Asociatie/Aso-Irobo-IT-SiteSource/composeApp/src/commonMain/kotlin/org/asoiroboit/project/screens/FTC.kt)
- [Proiecte.kt](file:///C:/Users/barbu/Desktop/Projects/App dev/Site Asociatie/Aso-Irobo-IT-SiteSource/composeApp/src/commonMain/kotlin/org/asoiroboit/project/screens/Proiecte.kt)

### Cleaned Up Imports

I also removed the unused `rememberScrollState` and `verticalScroll` imports from these files to keep the codebase clean.

## Verification Results

### Automated Tests
- Ran `:composeApp:assembleDebug` and the build finished successfully.

### Manual Verification
> [!IMPORTANT]
> Since this was a runtime crash, please deploy the app to your device and verify that:
> 1. The app no longer crashes when navigating between tabs.
> 2. The content in all screens remains scrollable (now handled by the outer `LazyColumn` in `App.kt`).
