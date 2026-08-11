# PROJECT DOCUMENTATION - COLLEGE MESS MANAGER

**Application Name:** College Mess Manager  
**Architecture:** Kotlin + Traditional XML Layouts (ViewBinding, Room Database, Coroutines, ViewPager2, Material Navigation)  
**Target Platform:** Android (Min SDK 24, Target SDK 36, Kotlin 2.0)  

---

## TABLE OF CONTENTS
1. [Overview & Project Purpose](#1-overview--project-purpose)
2. [Android Concepts & Code Mapping](#2-android-concepts--code-mapping)
3. [Screen-by-Screen Explanation](#3-screen-by-screen-explanation)
4. [File-by-File Explanation](#4-file-by-file-explanation)
5. [End-to-End Data Flow](#5-end-to-end-data-flow)
6. [Image Replacement Guide](#6-image-replacement-guide)
7. [How to Run the Application](#7-how-to-run-the-application)
8. [Viva Voce Q&A Preparation](#8-viva-voce-qa-preparation)

---

## 1. OVERVIEW & PROJECT PURPOSE

**College Mess Manager** is a complete, production-ready Android application built for college hostel students. It allows students to check their daily mess food schedule (Breakfast, Lunch, Snacks, Dinner), view detailed nutritional breakdowns (Protein, Carbs, Fats, Vitamins, Minerals), save favourite meals persistently using Room Database, receive notifications when favourite meals are served, submit feedback with ratings, and customize their session.

The project strictly adheres to standard Android View architecture:
- **Language:** 100% Kotlin
- **UI System:** Traditional XML Layouts with ViewBinding (No Jetpack Compose)
- **Database:** Room Database (SQLite ORM) with Kotlin Coroutines
- **Navigation:** BottomNavigationView + Slideable NavigationDrawer + ViewPager2 & TabLayout

---

## 2. ANDROID CONCEPTS & CODE MAPPING

Below is the detailed explanation for every Android concept requested in the project specification.

---

### 2.1 XML Layouts
- **What it is:** XML (Extensible Markup Language) files used to define the user interface (UI) declaratively in Android.
- **Why used:** Decouples UI visual presentation from Kotlin business logic.
- **Where used:** All layout files located in `app/src/main/res/layout/`.
- **Key Files:** `activity_login.xml`, `activity_main.xml`, `activity_food_details.xml`, `fragment_home.xml`, `fragment_menu.xml`, `fragment_account.xml`, `fragment_feedback.xml`, `item_food.xml`.

---

### 2.2 ConstraintLayout
- **What it is:** A flexible layout manager that allows placing views relative to each other or the parent container.
- **Why used:** Prevents deep layout nesting (flat hierarchy), improving rendering performance.
- **Where used:** `activity_login.xml`, `item_food.xml`.
- **Code Example (`activity_login.xml`):**
  ```xml
  app:layout_constraintTop_toBottomOf="@id/headerContainer"
  app:layout_constraintStart_toStartOf="parent"
  app:layout_constraintEnd_toEndOf="parent"
  ```

---

### 2.3 LinearLayout
- **What it is:** A view group that aligns child views linearly in either a Vertical or Horizontal direction.
- **Why used:** Simple, sequential arrangement of views such as forms, cards, and header text blocks.
- **Where used:** `drawer_header.xml`, `fragment_home.xml`, `item_favourite.xml`.

---

### 2.4 TextView
- **What it is:** User interface element used to display static or dynamic text to the user.
- **Why used:** Displays greetings, food names, timings, nutrition details, and quotes.
- **Where used:** `tvGreeting` in `HomeFragment.kt`, `tvFoodName` in `FoodAdapter.kt`.

---

### 2.5 EditText (TextInputEditText)
- **What it is:** An editable text field allowing user input.
- **Why used:** Used for entering Name, Email, Password on Login screen and Comments on Feedback screen.
- **Where used:** `etName`, `etEmail`, `etPassword` in `activity_login.xml`; `etFeedbackComments` in `fragment_feedback.xml`.

---

### 2.6 ImageView
- **What it is:** A view used to display graphical images or vector drawables.
- **Why used:** Renders mess logos, user profile photos, meal illustrations, and system icons.
- **Where used:** `ivCollegeLogo` in `LoginActivity`, `ivFood` in `FoodAdapter`, `ivAccountProfile` in `AccountFragment`.

---

### 2.7 Button
- **What it is:** A clickable UI widget that triggers user actions when pressed.
- **Why used:** Used to trigger Login, Feedback Submission, and Logout actions.
- **Where used:** `btnLogin` in `LoginActivity.kt`, `btnSubmitFeedback` in `FeedbackFragment.kt`.

---

### 2.8 CheckBox
- **What it is:** A two-state toggle button that can be checked or unchecked.
- **Why used:**
  1. "Remember Me on this device" on Login screen.
  2. Favourite toggle heart icon on food cards.
  3. "Would you recommend our mess?" on Feedback screen.
- **Where used:** `cbRememberMe` in `LoginActivity.kt`, `cbFavorite` in `item_food.xml`, `cbRecommend` in `FeedbackFragment.kt`.

---

### 2.9 RadioButton & RadioGroup
- **What it is:** RadioGroup holds multiple RadioButtons where selecting one automatically deselects all others in the group.
- **Why used:** Provides single-choice rating system (1 Star to 5 Stars) on Feedback screen.
- **Where used:** `rgRating` in `fragment_feedback.xml` (`rb1Star` to `rb5Stars`).
- **Code Snippet (`FeedbackFragment.kt`):**
  ```kotlin
  val selectedRadioId = binding.rgRating.checkedRadioButtonId
  val radioButton = binding.root.findViewById<RadioButton>(selectedRadioId)
  val selectedRating = radioButton?.text?.toString()
  ```

---

### 2.10 Toast
- **What it is:** A small pop-up notification window displaying quick feedback messages that automatically disappear.
- **Why used:** Informs users when login succeeds, favourite items are added/removed, or ratings are selected.
- **Where used:** `LoginActivity.kt`, `FoodAdapter.kt`, `FeedbackFragment.kt`, `AccountFragment.kt`.
- **Code Example:**
  ```kotlin
  Toast.makeText(context, "${food.foodName} added to Favourites! ❤️", Toast.LENGTH_SHORT).show()
  ```

---

### 2.11 Context
- **What it is:** An interface providing access to application environment resources, assets, databases, shared preferences, and system services.
- **Why used:** Needed to construct views, launch activities, access SQLite, and instantiate helpers.
- **Demonstration in Project:**
  - `this` inside Activity (`LoginActivity.kt`)
  - `requireContext()` inside Fragment (`HomeFragment.kt`, `AccountFragment.kt`)
  - `applicationContext` inside Services & Receivers (`MessReminderService.kt`, `MealReminderReceiver.kt`)
  - `parent.context` inside Adapter `onCreateViewHolder` (`FoodAdapter.kt`)

---

### 2.12 Explicit Intent
- **What it is:** An Intent that explicitly specifies the target component class name to be launched.
- **Why used:** Navigates directly between app screens within the same package.
- **Where used:**
  1. `LoginActivity` -> `MainActivity`
  2. `HomeFragment` / `DayMenuFragment` -> `FoodDetailsActivity`
  3. `AccountFragment` (Logout) -> `LoginActivity`
- **Code Example (`HomeFragment.kt`):**
  ```kotlin
  val intent = Intent(requireActivity(), FoodDetailsActivity::class.java).apply {
      putExtra("EXTRA_FOOD", food)
  }
  startActivity(intent)
  ```

---

### 2.13 Passing Data Between Activities
- **What it is:** Attaching extras (primitive types or `Serializable`/`Parcelable` objects) to an Intent using `putExtra()`.
- **Why used:** Transports food data (`Food` object) from menu screens to `FoodDetailsActivity`.
- **Where used:** `FoodDetailsActivity.kt` (`intent.getSerializableExtra("EXTRA_FOOD")`).

---

### 2.14 Implicit Intent
- **What it is:** An Intent that declares an action (e.g. `ACTION_VIEW`, `ACTION_SENDTO`) without naming a specific target class, allowing the OS to choose an external app.
- **Why used:**
  1. Opens the College Website in an external browser (`Intent.ACTION_VIEW`).
  2. Opens the default email app to send feedback (`Intent.ACTION_SENDTO` with `mailto:`).
- **Where used:** `AccountFragment.kt`.
- **Code Example:**
  ```kotlin
  // Open Website
  val websiteUri = Uri.parse("https://www.college.edu")
  val intent = Intent(Intent.ACTION_VIEW, websiteUri)
  startActivity(intent)

  // Send Email
  val emailUri = Uri.parse("mailto:mess.committee@college.edu?subject=Mess%20Feedback")
  val intent = Intent(Intent.ACTION_SENDTO, emailUri)
  startActivity(intent)
  ```

---

### 2.15 Toolbar & Toolbar Menus
- **What it is:** A action bar replacement that supports title, navigation drawer icon, and overflow options menu.
- **Why used:** Displays app title and options menu (Settings, About, Logout) on Account screen.
- **Where used:** `account_toolbar_menu.xml` inflated via `accountToolbar.setOnMenuItemClickListener` in `AccountFragment.kt`.

---

### 2.16 AlertDialog
- **What it is:** A modal dialog window with Title, Message, Positive ("Yes"), and Negative ("Cancel") buttons.
- **Why used:** Prompts confirmation before critical actions (Logout, Feedback submission) and displays About information.
- **Where used:** `AccountFragment.kt`, `FeedbackFragment.kt`, `MainActivity.kt`.
- **Code Example:**
  ```kotlin
  AlertDialog.Builder(requireContext())
      .setTitle("Logout Confirmation")
      .setMessage("Are you sure you want to logout?")
      .setPositiveButton("Yes") { dialog, _ -> /* Clear prefs & navigate */ }
      .setNegativeButton("Cancel", null)
      .show()
  ```

---

### 2.17 Spinner
- **What it is:** A dropdown menu allowing users to select one value from a list.
- **Why used:** Category selection (Food Quality, Cleanliness, Quantity, Timing, Staff Behaviour, Other) on Feedback screen.
- **Where used:** `spinnerCategory` in `fragment_feedback.xml` populated via `ArrayAdapter.createFromResource` from `arrays.xml`.

---

### 2.18 RecyclerView & Adapter
- **What it is:** An efficient view group for rendering scrollable lists of data items by recycling view holders.
- **Why used:** Renders meal cards for Today's menu, Weekly menu days, and Favourites list.
- **Where used:** `FoodAdapter.kt` (Home & Day Menu), `FavouriteAdapter.kt` (Account screen favourites).

---

### 2.19 Fragments
- **What it is:** Reusable UI components representing a portion of a user interface within an Activity.
- **Why used:** Modularizes app navigation screens inside `MainActivity`.
- **Where used:** `HomeFragment`, `MenuFragment`, `DayMenuFragment`, `AccountFragment`, `FeedbackFragment`.

---

### 2.20 BottomNavigationView
- **What it is:** A bottom navigation bar allowing single-tap switching between top-level app destinations.
- **Why used:** Provides quick access to Home, Weekly Menu, Account, and Feedback screens.
- **Where used:** `bottomNavigation` in `activity_main.xml` configured with `bottom_nav_menu.xml`.

---

### 2.21 Slideable Navigation Drawer (DrawerLayout + NavigationView)
- **What it is:** A panel that slides out from the left edge of the screen displaying app navigation links.
- **Why used:** Secondary navigation container housing profile header, Favourites shortcut, About, and Logout options.
- **Where used:** `drawerLayout` & `navigationView` in `activity_main.xml` synchronized with `ActionBarDrawerToggle`.

---

### 2.22 ViewPager2 & TabLayout
- **What it is:** `ViewPager2` allows horizontal page swiping, while `TabLayout` displays day tabs (`MON | TUE | WED | THU | FRI | SAT | SUN`). `TabLayoutMediator` synchronizes both.
- **Why used:** Enables smooth horizontal swiping between days of the week in the Weekly Menu section.
- **Where used:** `MenuFragment.kt` & `DayPagerAdapter.kt`.

---

### 2.23 SharedPreferences
- **What it is:** A lightweight key-value storage framework for persisting primitive data locally.
- **Why used:** Stores user name, email, login status (`isLoggedIn`), and "Remember Me" preference.
- **Where used:** `SharedPreferencesHelper.kt` used across `LoginActivity`, `HomeFragment`, `MainActivity`, `AccountFragment`.

---

### 2.24 Notifications & NotificationChannel
- **What it is:** System notifications posted to the status bar using `NotificationManager` and `NotificationCompat.Builder`. Android 8.0+ requires creating a `NotificationChannel`.
- **Why used:** Notifies student when today's mess menu contains a favourite food item.
- **Where used:** `NotificationHelper.kt`.

---

### 2.25 Runtime Permissions (Android 13+ POST_NOTIFICATIONS)
- **What it is:** Requesting permissions dynamically at runtime on Android 6.0+ (and `POST_NOTIFICATIONS` specifically on Android 13+ / API 33+).
- **Why used:** Required before sending system notifications on modern Android devices.
- **Where used:** `MainActivity.kt` (`registerForActivityResult(RequestPermission())`).

---

### 2.26 Service
- **What it is:** An application component that performs operations in the background without a user interface.
- **Why used:** Demonstrates background service execution for meal status reminders.
- **Where used:** `MessReminderService.kt`.

---

### 2.27 IntentService (Educational Sample)
- **What it is:** Deprecated background service class that processed requests asynchronously on a single worker thread.
- **Why used:** Educational demonstration explaining why it was deprecated (Android 11 / API 30 background execution limits) and modern alternatives (WorkManager, Coroutines).
- **Where used:** `MenuIntentService.kt`.

---

### 2.28 BroadcastReceiver
- **What it is:** An Android component that listens for system-wide or app-specific broadcast intents.
- **Why used:** Listens for alarm/reminder broadcasts, queries Room DB in background, and posts favourite food notifications.
- **Where used:** `MealReminderReceiver.kt`.

---

### 2.29 Drag and Drop
- **What it is:** Android API (`startDragAndDrop`, `OnTouchListener`, `OnDragListener`, `ClipData`) allowing users to drag UI elements across the screen.
- **Why used:** Allows long-pressing a favourite food item in `AccountFragment` and dragging it onto a visible drop zone ("Drag favourite food here to remove") to delete it from Room DB.
- **Where used:** `FavouriteAdapter.kt` & `AccountFragment.kt`.

---

### 2.30 Room Database, DAO, Repository & Coroutines
- **What it is:**
  - **Room:** SQLite Object Mapping Library.
  - **Entity (`FavouriteFood`):** Database table definition.
  - **DAO (`FavouriteFoodDao`):** SQL queries interface.
  - **Repository (`FavouriteRepository`):** Data abstraction layer.
  - **Coroutines:** Asynchronous non-blocking background thread execution (`Dispatchers.IO`).
- **Why used:** Provides permanent, thread-safe storage for favourite foods.
- **Where used:** `database/` and `repository/` packages.

---

### 2.31 ViewBinding
- **What it is:** A feature that generates a binding class for each XML layout file, providing compile-time null-safe and type-safe access to all views.
- **Why used:** Eliminates `findViewById()`, prevents NullPointerExceptions, and simplifies code readability.
- **Where used:** All Activities, Fragments, and Adapters.

---

## 3. SCREEN-BY-SCREEN EXPLANATION

```
+-----------------------------------------------------------------------------------+
|                               APP SCREEN FLOW                                    |
+-----------------------------------------------------------------------------------+
|                                                                                   |
|  [ LoginActivity ]                                                                |
|         │                                                                         |
|         ▼ (Explicit Intent)                                                       |
|  [ MainActivity ]                                                                 |
|         ├── BottomNavigationView ◄──────────────► Slideable NavigationDrawer       |
|         │         │                                        │                      |
|         │         ├── 1. HomeFragment                      ├── Home               |
|         │         │        └── Tap Food Card ──► [ FoodDetailsActivity ]          |
|         │         │                                        ├── Weekly Menu        |
|         │         ├── 2. MenuFragment (ViewPager2)         ├── Favourites         |
|         │         │        └── MON to SUN Days             ├── Account            |
|         │         │                                        ├── Feedback           |
|         │         ├── 3. AccountFragment                   ├── About              |
|         │         │        ├── Drag & Drop Favourites      └── Logout             |
|         │         │        └── Website / Email Intents                            |
|         │         │                                                               |
|         │         └── 4. FeedbackFragment                                         |
|         │                  └── Rating / Spinner / Submit                          |
+-----------------------------------------------------------------------------------+
```

---

## 4. FILE-BY-FILE EXPLANATION

### Activities
- **`LoginActivity.kt`:** Manages field validation, session saving in `SharedPreferences`, auto-login logic, and explicit intent navigation to `MainActivity`.
- **`MainActivity.kt`:** Hosts `BottomNavigationView`, `DrawerLayout`, `NavigationView`, fragment replacements, `POST_NOTIFICATIONS` permission launcher, and background service triggers.
- **`FoodDetailsActivity.kt`:** Displays full ingredients, detailed nutritional table (Protein, Carbs, Fats, Vitamins, Minerals), health benefits, and favourite state for a selected meal.

### Fragments
- **`HomeFragment.kt`:** Calculates time-based greeting, displays today's 4 meals, and observes Room favourites.
- **`MenuFragment.kt`:** Configures `ViewPager2` and `TabLayout` with `TabLayoutMediator` for swipable 7-day weekly menu.
- **`DayMenuFragment.kt`:** Renders 4 meal cards for a specific day inside `ViewPager2`.
- **`AccountFragment.kt`:** Displays profile stats, drag-to-remove target area, toolbar options menu, implicit intents (website/email), and logout dialog.
- **`FeedbackFragment.kt`:** Manages category Spinner, star rating RadioGroup, comments EditText, recommendation CheckBox, and submission AlertDialog.

### Database & Repository
- **`FavouriteFood.kt`:** Room entity storing `foodId`, `foodName`, `mealType`, `timing`, `day`, `imageResId`.
- **`FavouriteFoodDao.kt`:** Database interface providing `insert`, `delete`, `getAllFavourites`, `isFavourite`, and `getFavouriteCount`.
- **`AppDatabase.kt`:** Singleton Room Database builder.
- **`FavouriteRepository.kt`:** Clean abstraction layer connecting Room DAO with UI lifecycle components using Coroutines.

### Adapters
- **`FoodAdapter.kt`:** RecyclerView adapter for meal cards on Home and Day Menu screens.
- **`FavouriteAdapter.kt`:** RecyclerView adapter for Favourites list in Account screen supporting drag-and-drop touch listeners.
- **`DayPagerAdapter.kt`:** ViewPager2 FragmentStateAdapter managing 7 daily menu fragment pages.

### Services & Receivers
- **`MessReminderService.kt`:** Demonstrates lightweight background Service execution.
- **`MenuIntentService.kt`:** Educational sample explaining IntentService deprecation and modern alternatives.
- **`MealReminderReceiver.kt`:** BroadcastReceiver that inspects today's menu against Room favourites and posts system notifications.

### Data & Utilities
- **`SampleData.kt`:** Object providing 28 complete realistic Indian college mess meals for all 7 days x 4 meal types.
- **`SharedPreferencesHelper.kt`:** Encapsulates local session storage.
- **`NotificationHelper.kt`:** Manages NotificationChannel creation and posting system notifications.

---

## 5. END-TO-END DATA FLOW

1. **User Login:** User enters name/email -> `SharedPreferencesHelper` saves session -> `LoginActivity` launches `MainActivity` with explicit intent.
2. **Home Screen Greeting:** `HomeFragment` reads saved name from `SharedPreferencesHelper` -> Calculates time -> Displays `"Good Morning, Gayathry! 🌞"`.
3. **Weekly Menu Swiping:** User swipes `ViewPager2` -> `DayPagerAdapter` instantiates `DayMenuFragment` -> `SampleData` fetches 4 meal cards for selected day.
4. **Food Details:** User taps meal card -> Explicit intent opens `FoodDetailsActivity` with `Food` object extra -> Displays full nutrition facts.
5. **Favourites Persistence:** User toggles heart checkbox -> `FavouriteRepository` executes `insertFavourite` or `deleteById` via Coroutines -> Room Database updates SQLite file.
6. **Drag & Drop:** User long-presses item in Favourites -> `FavouriteAdapter` triggers `startDragAndDrop` -> User drops item on `layoutDropTarget` -> `AccountFragment` deletes item from Room DB.
7. **Notifications:** Alarm/Broadcast fires `MealReminderReceiver` -> Queries Room DB -> Matches today's menu -> `NotificationHelper` posts system notification.

---

## 6. IMAGE REPLACEMENT GUIDE

All image resources are located in the `app/src/main/res/drawable/` directory:

| Resource Name | Exact Path | Description | How to Replace |
|---|---|---|---|
| `app_background` | `res/drawable/app_background.jpg` | App-wide Background Pattern Wallpaper | Replace with `app_background.jpg` or `app_background.png` |
| `ic_logo` | `res/drawable/ic_logo.xml` | College / Mess Logo | Replace file with `ic_logo.png` or `ic_logo.jpg` (Update references if needed) |
| `ic_profile` | `res/drawable/ic_profile.xml` | Profile Picture | Replace file with `ic_profile.png` |
| `breakfast_image` | `res/drawable/breakfast_image.xml` | Breakfast Food Image | Replace file with `breakfast_image.png` |
| `lunch_image` | `res/drawable/lunch_image.xml` | Lunch Food Image | Replace file with `lunch_image.png` |
| `snacks_image` | `res/drawable/snacks_image.xml` | Snacks Food Image | Replace file with `snacks_image.png` |
| `dinner_image` | `res/drawable/dinner_image.xml` | Dinner Food Image | Replace file with `dinner_image.png` |

### Step-by-Step Instructions to Replace Placeholders with Real Photos:
1. Copy your JPG or PNG image files (e.g. `breakfast_photo.jpg`).
2. Rename file to lowercase with underscores only (e.g. `breakfast_image.png`).
3. Paste into `app/src/main/res/drawable/` (Overwrite existing XML vector files if using same name).
4. Rebuild project (`Build -> Rebuild Project` in Android Studio).

---

## 7. HOW TO RUN THE APPLICATION

1. Open **Android Studio** (2023.x or newer).
2. Select **File -> Open** and choose the `Project4` folder.
3. Allow Gradle Sync to finish.
4. Select an Emulator (Android 10+ recommended) or connect a physical Android device via USB Debugging.
5. Click the green **Run (Play)** button or press `Shift + F10`.
6. Command-line alternative:
   ```bash
   ./gradlew assembleDebug
   ```

---

## 8. VIVA VOCE Q&A PREPARATION

### Q1: Why did you use ViewBinding instead of findViewById?
**Answer:** ViewBinding generates direct references to all layout views at compile-time. It eliminates `findViewById()`, prevents `NullPointerException` (null safety), and prevents class cast exceptions (type safety).

### Q2: How does SharedPreferences keep the user logged in?
**Answer:** SharedPreferences writes key-value pairs (`isLoggedIn = true`, `rememberMe = true`) to an XML file inside the app's private data directory. On app startup, `LoginActivity` checks these values and immediately redirects to `MainActivity` if valid.

### Q3: Why is Room used instead of SQLiteOpenHelper?
**Answer:** Room is an abstraction layer over SQLite. It provides compile-time verification of SQL queries, reduces boilerplate code, supports Coroutines natively, and integrates with `LiveData` to automatically update the UI when data changes.

### Q4: How is Coroutines used in database operations?
**Answer:** Room database reads and writes cannot run on the Main UI thread because blocking UI rendering causes ANR (Application Not Responding) errors. Coroutines execute `suspend` DAO functions off the main thread using `Dispatchers.IO`.

### Q5: What is the difference between Explicit and Implicit Intents in your project?
**Answer:**
- **Explicit Intent:** Specifies the exact target class (`FoodDetailsActivity::class.java`) to open internal app screens.
- **Implicit Intent:** Declares an action (`Intent.ACTION_VIEW` or `Intent.ACTION_SENDTO`) allowing the Android OS to launch external applications like web browsers or email clients.

### Q6: Why is IntentService deprecated and what did you use instead?
**Answer:** `IntentService` was deprecated in API 30 because Android introduced background execution limits that stop services from running indefinitely in the background. Modern alternatives include **WorkManager** for scheduled background tasks and **Coroutines** for asynchronous tasks.

### Q7: How does your Time-Based Greeting work?
**Answer:** `HomeFragment` obtains a `Calendar` instance and checks `Calendar.HOUR_OF_DAY`. If hour < 12, it shows "Good Morning"; if between 12 and 16, "Good Afternoon"; otherwise "Good Evening", appended with the user name from `SharedPreferences`.

### Q8: How does Drag and Drop work in your Favourites section?
**Answer:** In `FavouriteAdapter`, long-pressing a card calls `view.startDragAndDrop()` with a `ClipData` object. In `AccountFragment`, `layoutDropTarget` listens via `setOnDragListener()`. When `ACTION_DROP` occurs, the item ID is extracted and deleted from Room DB.

---
*Documentation compiled for College Mess Manager project submission and viva presentation.*
