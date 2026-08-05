# Walkthrough - Fixing Infinite Height Constraint Crash

I have fixed the `java.lang.IllegalStateException` caused by nested scrollable components. The issue occurred because multiple screens were using `Modifier.verticalScroll` while being nested inside a `LazyColumn` in `App.kt`.

## Changes Made

### Removed Redundant Scrolling
I removed `Modifier.verticalScroll(rememberScrollState())` from the following screens:
- [HomeScreen.kt](file:///C:/Users/barbu/Desktop/Projects/App dev/Site Asociatie/Aso-Irobo-IT-SiteSource/composeApp/src/commonMain/kotlin/org/asoiroboit/project/screens/HomeScreen.kt)
- [AboutUs.kt](file:///C:/Users/barbu/Desktop/Projects/App dev/Site Asociatie/Aso-Irobo-IT-SiteSource/composeApp/src/commonMain/kotlin/org/asoiroboit/project/screens/AboutUs.kt)
- [EventsAndAnnouncements.kt](file:///C:/Users/barbu/Desktop/Projects/App dev/Site Asociatie/Aso-Irobo-IT-SiteSource/composeApp/src/commonMain/kotlin/org/asoiroboit/project/screens/EventsAndAnnouncements.kt)

### Cleaned Up Imports
Removed unused `rememberScrollState` and `verticalScroll` imports from the modified files to maintain code quality.

## Verification Results

### Automated Tests
- Ran `:composeApp:assembleDebug` and it finished successfully.

### Manual Verification Required
> [!IMPORTANT]
> Please deploy the application to your device or emulator and verify that:
> 1. Switching between "Home", "Despre Noi", and "Evenimente" tabs no longer causes a crash.
> 2. The content in these screens remains scrollable (now correctly handled by the outer `LazyColumn` in `App.kt`).
