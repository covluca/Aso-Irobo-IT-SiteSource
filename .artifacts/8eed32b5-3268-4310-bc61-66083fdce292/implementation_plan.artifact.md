# Implementation Plan - L3 Dashboard Refinement (Stats & Security)

This plan details the UI overhaul for the stats section and enhances the security of the backup links.

## Proposed Changes

### 1. Stats UI Redesign: Video Game Style Level Bars
I will replace the current numeric summary cards with individual boxes for each metric, featuring a "Level Bar" visual.

#### [MODIFY] [TeamManagement.kt](file:///C:/Users/barbu/Desktop/Projects/App dev/Site Asociatie/Aso-Irobo-IT-SiteSource/composeApp/src/commonMain/kotlin/org/asoiroboit/project/screens/TeamManagement.kt)
- **New Component: `StatLevelBarCard`**:
    - Displays the stat name (e.g., "Programming").
    - Features a horizontal progress bar (level bar) representing the value (0-100).
    - Shows the current value as a "Level" (e.g., `LVL 98`).
    - Styled to look like a gaming HUD element.
- **Stats Layout**:
    - metrics will be separated into individual cards:
        - Competență
        - Responsabilitate
        - Mechanical Skill
        - Programming Skill
        - Organization Skill
        - PR Skill
    - Displayed in a responsive grid.

### 2. Backup Links Security
I will restrict the visibility of sensitive n8n forms.

#### [MODIFY] [TeamManagement.kt](file:///C:/Users/barbu/Desktop/Projects/App dev/Site Asociatie/Aso-Irobo-IT-SiteSource/composeApp/src/commonMain/kotlin/org/asoiroboit/project/screens/TeamManagement.kt)
- **Update `BackupLinksSection`**:
    - Add `isAdmin: Boolean` parameter.
    - Filter the `forms` list:
        - **Regular Members**: See only "View stats" and "View tasks".
        - **Admins**: See all links.

### 3. Cleanup
- Remove the combined text strings (e.g., `98 / 98`) as requested.
- Ensure the layout remains clean and professional.

---

## Verification Plan

### Manual Verification
1. **Regular User View**:
    - Log in as a regular member.
    - Verify that only 2 backup buttons are visible.
    - Verify stats are displayed as individual level bars.
2. **Admin View**:
    - Log in as admin.
    - Verify all 10 backup buttons are visible.
3. **Visual Audit**: Confirm that no numeric `X / Y` strings remain in the stats section.
