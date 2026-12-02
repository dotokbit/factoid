**Languages:** English | [Русский](SPEC.ru.md)

#### TECHNICAL SPECIFICATION (SPEC) FOR THE ANDROID APPLICATION FACTOID

**Project name:** Factoid  
**Package / Application ID:** com.dotokbit.factoid

#### 1. CONCEPT

**Factoid** — a local minimalist Android board application for quickly capturing and visually structuring atomic facts. The application is designed to reduce working memory load and cognitive offloading (including for people with ADHD, autism, and AuDHD).

**Main principles of the application:**

* No authorization, registration, or cloud synchronization;
* Full autonomy: 100% local database storage on the device without a required internet connection;
* Instant launch and simple navigation between standard screens;
* Visual "matryoshka" structure without deep nesting, complex tables, or a spatial Canvas with 2D zoom;
* Minimization of visual noise and technical risks.

**Main task:** The user should be able to capture a short thesis (fact) in a couple of seconds and place it in a clear color grid of squares.

#### 2. DATA STRUCTURE

Application hierarchy: **Board -> Group -> Notebook -> Note/Fact (Factoid)**.
Separate system sections: **Inbox** for each board and a global **Trash**.

#### 2.1. Board

An isolated workspace (for example: *My board*, *Work*, *Home*, *Personal affairs*).

* **Fields:** unique id, name, createdAt.
* All Groups, Notebooks, and Factoids are strictly bound to a specific Board (FOREIGN KEY ... ON DELETE CASCADE).

#### 3. NOTEBOOK

The main visual container on the Board.

* **Fields:** unique id, boardId, name, colorIndex (0–11 from the Itten palette), createdAt, groupId (nullable).
* **Visual representation ("matryoshka"):**

  * Always displayed as an even square (aspectRatio 1:1), regardless of the number of entries inside.
  * Inside the square, under the Notebook title, a vertically scrollable list of mini-tiles with the beginning of the text of all active Factoids of this notebook is displayed.
* **Navigation:** a short tap on the Notebook square opens the screen of this Notebook.

#### 4. GROUP

A visual frame for combining Notebooks by meaning. It is not a folder and does not change the navigation depth.

* **Fields:** unique id, boardId, name, colorIndex (0–11), createdAt.
* A Notebook can belong to only one Group or be located on the Board outside groups (groupId = null).
* **Visual logic:**

  * Displayed as a rectangular container with a colored frame, semi-transparent background, and title, inside which the grid of Notebooks belonging to it is located.
  * An empty Group (0 notebooks) is displayed as a full-fledged container of minimum height with a hint for adding a notebook.

#### 5. ARRANGEMENT OF ELEMENTS ON THE BOARD

* The Board is a vertically scrollable area.
* The grid adapts to the screen width (minimum 2 columns on a smartphone, up to 6 columns on a tablet).
* Groups with nested Notebooks are displayed first, then Notebooks without a group (without manual drag-and-drop in the MVP).

#### 6. SORTING

In the Navigation Drawer, a sorting mode switcher is available for the active Board:

1. **Alphabetically** (by name, case-insensitive).
2. **By creation date.**

**Sorting rules:**

* Groups are sorted among themselves.
* Notebooks without a Group are sorted among themselves.
* Notebooks inside each Group are sorted relative to other Notebooks of the same Group.

#### 7. FACTOID (ATOMIC FACT)

A short thesis note without a title, tags, or formatting.

* **Fields:** unique id, text, boardId, notebookId (null if in the Inbox), createdAt, updatedAt, isDeleted flag (presence in the Trash).
* **Length limit:** maximum **60 characters** in the base version (with an N / 60 counter displayed during input and editing).

#### 8. BOARD SCREEN (MAIN SCREEN)

* **Top bar (TopAppBar):** button for opening the side menu, name of the active Board, search button.
* **Main area:** scrollable visual grid of Groups and square Notebooks.
* **Bottom part:** fixed FAB **+** button for quick input.

#### 9. TRANSITION TO A NOTEBOOK

* A short tap on the Notebook square opens its screen via Jetpack Navigation Compose.
* Return to the Board is performed by the system gesture/button *Back* or the arrow in the TopAppBar.

#### 10. NOTEBOOK SCREEN

* **Top bar:** back arrow and Notebook name.
* **Main area:** square grid of Factoid cards (aspectRatio 1:1) with **3 cards per row** (GridCells.Fixed(3)), colored in the Notebook color.

  * Inside the card, only the fact text itself is displayed (without creation/modification dates to exclude visual noise).
  * If the text (up to 60 characters) does not fit into the visible area of the square, it freely scrolls vertically inside the card itself with a finger.
* **Bottom part:** fixed FAB **+** button for adding a new fact directly to the open Notebook.
* **Interaction with the Factoid card:**

  * *Short tap:* performs no actions (protection against accidental triggers during scrolling).
  * *Long tap:* opens the action menu: **"Edit"**, **"Move"** (to another Notebook or to the Inbox of the current Board), **"Delete"** (moves to the global Trash, isDeleted = true).

#### 11. GROUP MANAGEMENT

* **Creation:** long tap on an empty area of the Board OR the item *"Create group"* in the side menu -> name input.
* **Management:** long tap on the Group frame/title -> **"Rename"**, **"Change color"**, **"Delete"**.
* **Deleting a Group:** only the Group frame is deleted; all Notebooks inside remain on the Board without a group (groupId = null), their notes are not affected.

#### 12. NOTEBOOK MANAGEMENT

* **Management:** long tap on the Notebook square -> **"Rename"**, **"Change color"**, **"Add to group"** (select an existing one or create a new one) / **"Remove from group"**, **"Delete"**.
* **Deleting a Notebook:** the Notebook is deleted, and all its active Factoids are automatically moved to the **Inbox** of the current Board (notebookId = null).

#### 13. INBOX

* An out-of-structure buffer for quickly saving facts, isolated for each Board.
* Opened from the side menu.
* Displayed as a vertical list of full-width cards.
* Actions on long tap: **"Edit"**, **"Move"** (to a selected Notebook of the current Board), **"Delete"** (to the Trash).

#### 14. QUICK INPUT

* Pressing the FAB **+** on the Board screen opens a modal bottom sheet (ModalBottomSheet).
* **Fields:**

  * Fact text input field (up to 60 characters with a counter);
  * Destination selection: **"Inbox"** (default), **"Existing Notebook"**, or **"Create new Notebook"** (with input of its name);
  * Save button.

#### 15. SEARCH

* Instant full-text search over the text of all active Factoids (isDeleted = false) of the current Board.
* When a found card is clicked, the search closes and the corresponding Notebook opens (or the Inbox if notebookId == null).

#### 16. BOARD MANAGEMENT

* Available in the upper part of the Navigation Drawer: list of all Boards, switching the active Board, **"Create board"**, **"Rename board"**, **"Delete board"**.
* **Deleting a Board:** an irreversible operation with a confirmation dialog. Deletes the Board itself, its Groups, Notebooks, and all its Factoids (including the Inbox and Trash of this Board).

#### 17. TRASH

* A global section of the application (accessible from the side menu with a counter of deleted items), where all Factoids with isDeleted = true from all boards are collected.
* **Actions with an item:**

  * **"Restore":** selection of an existing Notebook or Inbox of the original Board (if the original Board was deleted — selection of any existing Board);
  * **"Delete permanently"** (with confirmation).
* **Clearing:** **"Empty trash"** button with confirmation (complete deletion of all records from the DB).

#### 18. COLOR SYSTEM

* A fixed palette of **12 soft pastel shades** based on the Itten color wheel (*Yellow, Yellow-orange, Orange, Red-orange, Red, Red-violet, Violet, Blue-violet, Blue, Blue-green, Green, Yellow-green*).
* The text color and mini-tiles over the colored background are automatically calculated by relative luminance (WCAG) to ensure comfortable contrast.

#### 19. SETTINGS AND BACKUP

The **"Settings"** section in the side menu uses the system **Android Storage Access Framework (SAF)**:

* **Data export:** serializes the entire database (Boards, Groups, Notebooks, Factoids) into a single JSON file with schema versioning (version = 1). Allows saving the file to the device or sending it via the system *"Share"* menu.
* **Data import:** selection of a JSON file with a mandatory overwrite confirmation dialog. Before clearing the DB, strict validation of the structure and foreign keys of the JSON is performed (on error, existing data remains untouched).

#### 20. "ABOUT" SCREEN

A separate screen in the side menu (AboutScreen), containing:

* Application name, release year, and current version from PackageInfo;
* A brief description of the application concept;
* Developer contact email (dotokbit@gmail.com) with copying to the clipboard on click;
* System buttons **"Recommend to a friend"** (Intent.ACTION_SEND) and **"Rate the app"** (market://details?id=com.dotokbit.factoid).

#### 21. FIRST LAUNCH

On the first launch (if the boards table is empty), the start Board **"My board"** is automatically created and opened.

#### 22. TECHNICAL REQUIREMENTS AND ARCHITECTURE

* **Language and platform:** Kotlin, Min SDK API 26 (Android 8.0+), Target SDK API 35.
* **UI:** Jetpack Compose, Material Design 3, Jetpack Navigation Compose.
* **Database:** Room (SQLite) with indexes, transactions, and cascading deletion.
* **Asynchrony:** Kotlin Coroutines, StateFlow / Flow.
* **Serialization:** Kotlinx Serialization (JSON).
* **Architecture:** MVVM with unidirectional data flow (Compose UI -> MainViewModel -> FactoidRepository -> Room DAOs).
