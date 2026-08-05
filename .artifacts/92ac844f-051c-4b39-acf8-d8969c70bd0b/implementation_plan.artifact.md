# Fix IllegalStateException due to nested scrollable components

The application is crashing with `java.lang.IllegalStateException: Vertically scrollable component was measured with an infinity maximum height constraints`. This is a common issue in Jetpack Compose when a scrollable layout (like a `Column` with `Modifier.verticalScroll`) is placed inside another layout that provides infinite height constraints (like a `LazyColumn`).

In this project, `App.kt` uses a `LazyColumn` for the entire screen content, and the individual screens (e.g., `HomeScreen`, `AboutUs`, `Proiecte`) also use `Modifier.verticalScroll`. This nesting causes the crash.

## Proposed Changes

I will remove the redundant `verticalScroll` modifiers from all screen composables that are hosted within the `LazyColumn` in `App.kt`. This will allow the outer `LazyColumn` to handle the scrolling for the entire page, which is the intended behavior.

### screens Component

#### [MODIFY] [HomeScreen.kt](file:///C:/Users/barbu/Desktop/Projects/App dev/Site Asociatie/Aso-Irobo-IT-SiteSource/composeApp/src/commonMain/kotlin/org/asoiroboit/project/screens/HomeScreen.kt)
- Remove `Modifier.verticalScroll(rememberScrollState())` from the main `Column`.
- Remove unused `rememberScrollState` and `verticalScroll` imports.

#### [MODIFY] [AboutUs.kt](file:///C:/Users/barbu/Desktop/Projects/App dev/Site Asociatie/Aso-Irobo-IT-SiteSource/composeApp/src/commonMain/kotlin/org/asoiroboit/project/screens/AboutUs.kt)
- Remove `Modifier.verticalScroll(rememberScrollState())` from the main `Column`.
- Remove unused `rememberScrollState` and `verticalScroll` imports.

#### [MODIFY] [EventsAndAnnouncements.kt](file:///C:/Users/barbu/Desktop/Projects/App dev/Site Asociatie/Aso-Irobo-IT-SiteSource/composeApp/src/commonMain/kotlin/org/asoiroboit/project/screens/EventsAndAnnouncements.kt)
- Remove `Modifier.verticalScroll(rememberScrollState())` from the main `Column`.
- Remove unused `rememberScrollState` and `verticalScroll` imports.

#### [MODIFY] [FLL.kt](file:///C:/Users/barbu/Desktop/Projects/App dev/Site Asociatie/Aso-Irobo-IT-SiteSource/composeApp/src/commonMain/kotlin/org/asoiroboit/project/screens/FLL.kt)
- Remove `Modifier.verticalScroll(rememberScrollState())` from the main `Column`.
- Remove unused `rememberScrollState` and `verticalScroll` imports.

#### [MODIFY] [FTC.kt](file:///C:/Users/barbu/Desktop/Projects/App dev/Site Asociatie/Aso-Irobo-IT-SiteSource/composeApp/src/commonMain/kotlin/org/asoiroboit/project/screens/FTC.kt)
- Remove `Modifier.verticalScroll(rememberScrollState())` from the main `Column`.
- Remove unused `rememberScrollState` and `verticalScroll` imports.

#### [MODIFY] [Proiecte.kt](file:///C:/Users/barbu/Desktop/Projects/App dev/Site Asociatie/Aso-Irobo-IT-SiteSource/composeApp/src/commonMain/kotlin/org/asoiroboit/project/screens/Proiecte.kt)
- Remove `Modifier.verticalScroll(rememberScrollState())` from the main `Column`.
- Remove unused `rememberScrollState` and `verticalScroll` imports.

## Verification Plan

### Manual Verification
- Deploy the application to an Android device or emulator.
- Navigate through all tabs (Home, Despre Noi, Proiecte, etc.) to ensure no crashes occur.
- Verify that scrolling still works correctly (handled by the outer `LazyColumn` in `App.kt`).
