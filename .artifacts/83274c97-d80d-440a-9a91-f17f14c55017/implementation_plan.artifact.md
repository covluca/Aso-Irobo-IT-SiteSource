# Implementation Plan - Fix Infinite Height Constraint Crash

The application crashes with an `IllegalStateException` due to nested scrollable components. Specifically, `HomeScreen`, `AboutUs`, and `EventsAndAnnouncements` use `Modifier.verticalScroll`, but they are nested inside a `LazyColumn` in `App.kt`.

## Proposed Changes

### [Component Name] - Screens

I will remove the redundant `verticalScroll` modifiers from the screens that are hosted within the main `LazyColumn`.

#### [MODIFY] [HomeScreen.kt](file:///C:/Users/barbu/Desktop/Projects/App dev/Site Asociatie/Aso-Irobo-IT-SiteSource/composeApp/src/commonMain/kotlin/org/asoiroboit/project/screens/HomeScreen.kt)
- Remove `Modifier.verticalScroll(rememberScrollState())` from the main `Column`.
- Remove the unused `rememberScrollState()` import and call.

#### [MODIFY] [AboutUs.kt](file:///C:/Users/barbu/Desktop/Projects/App dev/Site Asociatie/Aso-Irobo-IT-SiteSource/composeApp/src/commonMain/kotlin/org/asoiroboit/project/screens/AboutUs.kt)
- Remove `Modifier.verticalScroll(rememberScrollState())` from the main `Column`.
- Remove the unused `rememberScrollState()` import and call.

#### [MODIFY] [EventsAndAnnouncements.kt](file:///C:/Users/barbu/Desktop/Projects/App dev/Site Asociatie/Aso-Irobo-IT-SiteSource/composeApp/src/commonMain/kotlin/org/asoiroboit/project/screens/EventsAndAnnouncements.kt)
- Remove `Modifier.verticalScroll(rememberScrollState())` from the main `Column`.
- Remove the unused `rememberScrollState()` import and call.

## Verification Plan

### Automated Tests
- I will attempt a build to ensure no syntax errors were introduced.

### Manual Verification
- Deploy the app and verify that switching between tabs no longer causes a crash.
- Verify that scrolling still works correctly (handled by the outer `LazyColumn` in `App.kt`).
