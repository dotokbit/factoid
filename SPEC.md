**Languages:** English | [Русский](SPEC.ru.md)

# TECHNICAL SPECIFICATION (TS) FOR MVP ANDROID APP DEVELOPMENT

**Project name:** Factoid (working title)

## 1. CONCEPT

Factoid is a local, minimalist Android board application for structuring atomic facts. The app is designed for users who need to reduce working memory load, including people with ADHD, autism, and AuDHD.

**Core principles of the app:**

- No authentication and no cloud sync;
- No mandatory internet connection;
- Instant launch and 100% local on-device database storage;
- Simple navigation between standard screens;
- No complex graphics, Canvas, 2D zoom, or spatial animations;
- Minimization of technical risks and potential bugs.

**Primary goal:** The user must be able to record an individual fact as quickly as possible and then place it into a simple visual structure, where each Notebook is represented as a separate square.

## 2. DATA STRUCTURE

App hierarchy: Board -> Group -> Notebook -> Note/Fact (Factoid). Separately: Inbox and Trash.

### 2.1. Board

An isolated data space (e.g., Work, Home, Personal).

- Fields: unique ID, name, creation date.
- All Notebooks and Factoids belong to a specific Board.

## 3. NOTEBOOK

The primary visual object of the Board.

- Fields: unique ID, Board ID, text name, color index (from a 12-color palette), creation date, Group ID (nullable).
- Visual representation: always displayed as a square (aspect ratio 1:1). The shape and size of the square do not depend on the number of Factoids it contains.
- A short tap on a Notebook opens a separate screen with the list of its Factoids.

## 4. GROUP

A visual grouping of Notebooks only. It is not a folder, does not contain nested folders, and does not change navigation.

- Fields: unique ID, Board ID, name, color index (from the palette), creation date.
- A Notebook can belong to only one Group or to no Group.
- Visual logic: displayed as a square/rectangular frame with a title and padding around the Notebooks that belong to it. The Notebooks inside remain separate squares. Empty space inside the frame is normal. If the Group is empty (0 notebooks), it is displayed as an empty frame of minimum size with a title.

## 5. LAYOUT OF NOTEBOOKS ON THE BOARD

- The Board is a vertically scrollable area.
- Elements are automatically arranged in a grid (no manual drag-and-drop in the MVP).
- Groups and Notebooks without a Group are placed on the Board according to the sorting rules.

## 6. SORTING

Two sorting modes for the current Board (toggle in the menu or top bar):

- Alphabetical (by name).
- By creation date.

**Sorting rules:**

- Groups are sorted among themselves by the selected rule.
- Notebooks without a Group are sorted among themselves by the selected rule.
- Notebooks inside a Group are sorted only relative to other Notebooks of the same Group. Group membership does not change.

## 7. FACTOID

An atomic text note without a title.

- Fields: unique ID, text, Board ID, Notebook ID (null if in Inbox), creation date, last modified date, isDeleted flag (presence in Trash).

## 8. BOARD SCREEN (MAIN SCREEN)

- Top bar: current Board name, menu button (Navigation Drawer or Dropdown), search button.
- Main area: scrollable grid of Notebooks and visual Groups.
- Bottom: fixed FAB "+" button.

## 9. NAVIGATION TO NOTEBOOK

- A short tap on a Notebook opens a separate screen via Jetpack Navigation Compose.
- Return is performed via the system Back button or the Back arrow in the TopAppBar.

## 10. NOTEBOOK SCREEN

- Top bar: back arrow, Notebook name.
- Main area: vertically scrollable list of Factoids. Each Factoid is a separate visual card/tile with padding.
- Factoid interaction:
  - Short tap: nothing happens (protection against accidental taps).
  - Long tap: opens a context menu/dialog: "Edit", "Move" (to another Notebook or to the Inbox of the current Board), "Delete" (moves to global Trash, isDeleted = true).

## 11. GROUP MANAGEMENT

- Creation: long tap on empty Board space -> context menu "Create group" -> enter name.
- Management: long tap on the Group frame/title -> "Rename", "Change color", "Delete".
- Deleting a Group: only the frame is deleted. The Notebooks inside are not deleted; they remain on the Board and receive the status "no Group". Factoids are unchanged.

## 12. NOTEBOOK MANAGEMENT

- A long tap on a Notebook opens a menu: "Rename", "Change color", "Add to group" (select an existing one or create a new one, or remove from group), "Delete".
- Deleting a Notebook: the Notebook itself is deleted, and all its active Factoids are automatically moved to the Inbox of the current Board (notebookId = null).

## 13. INBOX / STORAGE

A non-structural space for quickly saving Factoids, unique to each Board.

- Not displayed on the Board grid; opened from the current Board's menu.
- Displayed as a vertical list of tiles. Available actions on long tap: edit, move to an existing Notebook, delete to Trash.

## 14. QUICK INPUT

Pressing the FAB "+" on the Board screen opens a quick input dialog/BottomSheet.

- Fields: text field for the fact, destination selection ("Storage" — default, "Existing Notebook", "Create new Notebook" with name input), add button. After adding, the form closes.

## 15. SEARCH

- Search across the text of all active Factoids (isDeleted = false) of the current Board.
- When a result is clicked: search closes, and the Notebook screen of that Factoid opens (or the Inbox screen if notebookId == null).

## 16. BOARD MANAGEMENT

Via the side/top menu the following are available: list of Boards, switching between them, creating a new one (immediately becomes active), renaming, deleting.

- Deleting a Board: irreversible, requires a confirmation dialog. Deletes the Board, its Groups, Notebooks, and all its Factoids (including the Inbox and Trash of that Board).

## 17. TRASH

A global app section (accessible from the menu) where all Factoids with isDeleted = true are collected.

- Actions with an item: "Restore" (select an existing Notebook or the Inbox of the original Board; if the original Board has been deleted — select any existing Board), "Delete permanently".
- Clearing: "Empty trash" button with confirmation (complete removal from the DB).

## 18. COLOR SYSTEM

A fixed palette of 12 soft UI shades based on the Itten color wheel (Yellow, Yellow-orange, Orange, Red-orange, Red, Red-violet, Violet, Blue-violet, Blue, Blue-green, Green, Yellow-green).

- Colors are not too saturated, comfortable for the eyes.
- The text color on top of a tile is selected automatically (dark or light) depending on the background lightness to ensure contrast.

## 19. EXPORT AND IMPORT (BACKUP)

Available in the "Settings" section via the Android Storage Access Framework (SAF).

- Export: generates a single JSON file with the entire database (Boards, Groups, Notebooks, Factoids). Allows saving the file or sending it via the system Share.
- Import: select a JSON file. A mandatory warning about full overwrite of current data. After confirmation, validates the JSON (on error, current data is not deleted), clears the DB, and restores data from the file.

## 20. FIRST LAUNCH

On first launch (if there is not a single Board in the DB), a Board named "My board" is automatically created and opened.

## 21. TECHNICAL REQUIREMENTS AND CONSTRAINTS

- Stack: Kotlin, Jetpack Compose (Material 3), Jetpack Navigation Compose, Room, Kotlin Coroutines, StateFlow/Flow, Kotlinx Serialization (or Gson) for JSON, Android SAF. Min SDK: API 26.
- Architecture: MVVM (Compose UI -> ViewModel -> Repository -> Room Database).
- Strictly excluded from the MVP: cloud, accounts, drag-and-drop, 2D zoom, Canvas, attachments/images/audio, tags, Markdown, reminders.

## 22. MVP READINESS CRITERIA

All scenarios from sections 8–20 function fully offline, without data loss on app restart.
