# Implementation Plan - Fix L3 Dashboard Visibility

This plan addresses the issue where tasks are not visible on the L3 Dashboard despite being correctly fetched and decoded.

## Analysis
The root cause is likely a layout conflict. The entire application is wrapped in a `LazyColumn` in `App.kt`. Inside this, the L3 Dashboard uses `Modifier.weight(1f)` and a nested `LazyColumn`. In Compose, `weight` and `LazyColumn` often collapse to zero height when placed inside a parent with unconstrained height (like another `LazyColumn`).

## Proposed Changes

### 1. Fix Layout Collapsing ([TeamManagement.kt](file:///C:/Users/barbu/Desktop/Projects/App dev/Site Asociatie/Aso-Irobo-IT-SiteSource/composeApp/src/commonMain/kotlin/org/asoiroboit/project/screens/TeamManagement.kt))
- **Remove `weight(1f)`**: Remove the weight from the tasks `ElevatedCard`. This allows it to take as much space as its content needs.
- **Replace Nested `LazyColumn`**: Since the parent page is already scrollable, replace the internal `LazyColumn` with a standard `Column`. This avoids nested scrolling issues and ensures all tasks are rendered as part of the main scrollable list.
- **Diagnostics**: Add text indicators for the number of tasks found, which will be visible even if the list rendering fails.

### 2. Robust Stats Key Matching ([WebhookService.kt](file:///C:/Users/barbu/Desktop/Projects/App dev/Site Asociatie/Aso-Irobo-IT-SiteSource/composeApp/src/commonMain/kotlin/org/asoiroboit/project/WebhookService.kt))
- **Key Normalization**: Use `trim()` and case-insensitive checks when looking for the username key in the stats response to ensure a perfect match.

---

## Verification Plan

### Manual Verification
1. **Refresh Dashboard**: Verify that the "ACTIVE (2)" header is visible.
2. **Task List**: Confirm that the two tasks ("dezasamblat" and "test123") appear in the table.
3. **Scroll Check**: Verify that the entire dashboard scrolls smoothly as a single unit.
4. **Stats Check**: Confirm stats (Competence, Skills) are now filled with the values from the log (98).
