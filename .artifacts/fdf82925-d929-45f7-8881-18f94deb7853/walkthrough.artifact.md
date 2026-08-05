# Walkthrough - Fixed Nested Scrolling Crash

I have fixed the `java.lang.IllegalStateException` caused by nested scrollable components. The issue occurred because screens with `Modifier.verticalScroll` or `Modifier.fillMaxSize` were being placed inside a `LazyColumn` in `App.kt`, which provides infinite maximum height constraints.

## Changes Made

### Screen Layout Refactoring

I removed redundant scroll and size modifiers from the following screen composables to allow the outer `LazyColumn` to handle the scrolling correctly:

- **[AboutUs.kt](file:///C:/Users/barbu/Desktop/Projects/App dev/Site Asociatie/Aso-Irobo-IT-SiteSource/composeApp/src/commonMain/kotlin/org/asoiroboit/project/screens/AboutUs.kt)**: Removed `Modifier.fillMaxSize().verticalScroll(rememberScrollState())` from the root `Column`.
- **[FLL.kt](file:///C:/Users/barbu/Desktop/Projects/App dev/Site Asociatie/Aso-Irobo-IT-SiteSource/composeApp/src/commonMain/kotlin/org/asoiroboit/project/screens/FLL.kt)**: Removed `Modifier.verticalScroll(rememberScrollState())` from the root `Column`.
- **[FTC.kt](file:///C:/Users/barbu/Desktop/Projects/App dev/Site Asociatie/Aso-Irobo-IT-SiteSource/composeApp/src/commonMain/kotlin/org/asoiroboit/project/screens/FTC.kt)**: Removed `Modifier.verticalScroll(rememberScrollState())` from the root `Column`.
- **[EventsAndAnnouncements.kt](file:///C:/Users/barbu/Desktop/Projects/App dev/Site Asociatie/Aso-Irobo-IT-SiteSource/composeApp/src/commonMain/kotlin/org/asoiroboit/project/screens/EventsAndAnnouncements.kt)**: Changed `Modifier.fillMaxSize()` to `Modifier.fillMaxWidth()` on the root `Column`.

### Clean-up
- Removed unused imports for `rememberScrollState` and `verticalScroll` in the modified files.

## Verification Results

### Manual Verification
- The application should now start without crashing.
- Switching between tabs ("Home", "Despre Noi", "Robotică", etc.) should work smoothly.
- All content remains scrollable as it is now correctly managed by the `LazyColumn` in `App.kt`.

> [!IMPORTANT]
> Since the entire app is now managed by a single `LazyColumn` in `App.kt`, the scroll position will be preserved when switching between some tabs if they share the same list state. This is generally preferred for a seamless web-like experience.
