# Implementation Plan - Advanced UI Overhaul & Content Consolidation

This plan focuses on fixing the layout issues in "Despre Noi", refining the Home screen with a proper photo carousel, and ensuring all content is centered and professionally presented.

## User Review Required

> [!IMPORTANT]
> The "Despre Noi" section will be entirely centered. The fragmented left-aligned text seen in previous versions will be moved into centered, constrained containers for a professional look.

> [!NOTE]
> All emojis will be removed globally. The "Vasilati" event will be removed, and social media links will be added to all verified events.

## Proposed Changes

### 1. Home Screen: Carousel & Balanced Cards
- **[MODIFY] [HomeScreen.kt](file:///C:/Users/barbu/Desktop/Projects/App dev/Site Asociatie/Aso-Irobo-IT-SiteSource/composeApp/src/commonMain/kotlin/org/asoiroboit/project/screens/HomeScreen.kt)**:
    - **`HomeCarousel`**: Implement a proper carousel using `HorizontalPager`. Use `ContentScale.Fit` to show the **entire image** without cropping. Limit height to `400.dp`.
    - **`TwoSurface`**: Redesign as compact, centered cards. Remove `aspectRatio` to prevent them from becoming too large. Improve the mission/description text.
    - **Cleanup**: Remove `ImagineEchipa` and any remaining emojis.

### 2. Consolidated "Despre Noi" (Single Page)
- **[MODIFY] [AboutUs.kt](file:///C:/Users/barbu/Desktop/Projects/App dev/Site Asociatie/Aso-Irobo-IT-SiteSource/composeApp/src/commonMain/kotlin/org/asoiroboit/project/screens/AboutUs.kt)**:
    - **Layout**: Use a single root `Column` that centers its children.
    - **Sections**: Wrap each section (`Mission`, `Team`, `Partners`, `Contact`, `Reports`) in a `Column` with `horizontalAlignment = Alignment.CenterHorizontally` and `widthIn(max = 800.dp)`.
    - **Auto-Scroll**: Maintain the `BringIntoViewRequester` logic to allow toolbar items to scroll to specific sections.
    - **Team Cards**: Improve design (add border, better spacing, remove emojis).

### 3. Project "VoTIN" Journey
- **[MODIFY] [Proiecte.kt](file:///C:/Users/barbu/Desktop/Projects/App dev/Site Asociatie/Aso-Irobo-IT-SiteSource/composeApp/src/commonMain/kotlin/org/asoiroboit/project/screens/Proiecte.kt)**:
    - Enrich the `Erasmus` section to describe the project as a journey: "Pitești pe stilul meu", "VoTIN App Launch", and "Mayor for a Day".
    - Add verified social media link buttons to these milestones.

### 4. Events & Announcements
- **[MODIFY] [EventsAndAnnouncements.kt](file:///C:/Users/barbu/Desktop/Projects/App dev/Site Asociatie/Aso-Irobo-IT-SiteSource/composeApp/src/commonMain/kotlin/org/asoiroboit/project/screens/EventsAndAnnouncements.kt)**:
    - Remove "Vasilati".
    - Add buttons linking to official Facebook/Instagram posts for each event.
    - Ensure only official sources are used (`Aso Irobo It`, `@aso.irobo.it`, `@4DRobotics_team`).

### 5. Centered Galleries
- **[MODIFY] [CommonComponents.kt](file:///C:/Users/barbu/Desktop/Projects/App dev/Site Asociatie/Aso-Irobo-IT-SiteSource/composeApp/src/commonMain/kotlin/org/asoiroboit/project/screens/CommonComponents.kt)** & **[FTC.kt/FLL.kt]**:
    - Ensure `FlowRow` in galleries uses `Arrangement.Center` for complete horizontal centering.

## Verification Plan

### Manual Verification
- **Home**: Verify carousel cycles and shows full images. Verify cards are reasonably sized.
- **Despre Noi**: Verify all content (text, cards, logos) is centered and professional.
- **Navigation**: Click "Contact" in the dropdown and verify it scrolls to the Contact section on the single page.
- **Content**: Verify social links work and "Vasilati" is gone.
