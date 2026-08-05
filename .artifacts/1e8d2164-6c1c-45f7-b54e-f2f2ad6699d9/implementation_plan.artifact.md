# Implementation Plan - Countdown, New Events & Hero Image

Activate the functional countdown timer, add specific project launch events, and update the hero image on the "Evenimente" page.

## Proposed Changes

### 1. Update Event Data ([EventsAndAnnouncements.kt](file:///C:/Users/barbu/Desktop/Projects/App dev/Site Asociatie/Aso-Irobo-IT-SiteSource/composeApp/src/commonMain/kotlin/org/asoiroboit/project/screens/EventsAndAnnouncements.kt))
- Add the following events to `upcomingEventsList`:
    - **Aug 20, 2026**: Lansare acreditare Erasmus+ adulți.
    - **Sep 3, 2026**: Lansare proiect "Tineri activi pentru viitor" (Partener: Consiliul Județean).
    - **Sep 8, 2026**: Lansare proiect de solidaritate "Ne place IT".
- Ensure the list remains chronologically sorted.

### 2. Functional Countdown Logic ([EventsAndAnnouncements.kt](file:///C:/Users/barbu/Desktop/Projects/App dev/Site Asociatie/Aso-Irobo-IT-SiteSource/composeApp/src/commonMain/kotlin/org/asoiroboit/project/screens/EventsAndAnnouncements.kt))
- Implement real-time countdown in `NextEventCard`:
    - Use `LaunchedEffect` with a 1-second delay loop.
    - Calculate the difference between `Clock.System.now()` and the next event's timestamp.
    - Update the UI state for Days, Hours, Minutes, and Seconds.

### 3. Hero Image Update ([EventsAndAnnouncements.kt](file:///C:/Users/barbu/Desktop/Projects/App dev/Site Asociatie/Aso-Irobo-IT-SiteSource/composeApp/src/commonMain/kotlin/org/asoiroboit/project/screens/EventsAndAnnouncements.kt))
- Replace the current image in `EventsHeroSection` with the new team photo provided by the user.
- **Note**: I need the resource name for the uploaded image (e.g., `evenimente_hero`, `Ftc16`). If not yet added, please add it to the `drawable` resources.

## Verification Plan

### Manual Verification
- **New Events**: Verify all 3 events appear in the grid and are highlighted in the calendar.
- **Live Countdown**: Observe the numbers ticking down every second.
- **Hero Image**: Confirm the new photo is correctly displayed with the dot grid overlay.
