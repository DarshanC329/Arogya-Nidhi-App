# Arogya Nidhi - Native Android (Kotlin + Room)

This folder contains a complete offline Android app implementation.

## Tech Stack
- Kotlin
- XML layouts
- MVVM (ViewModel + LiveData)
- Room Database

## Screens
- Quiz screen: `QuizActivity`
- Result screen: `ResultActivity`

## Offline Flow
1. User answers 5 eligibility questions.
2. Eligibility is computed locally in Kotlin (`EligibilityEngine`).
3. Answers + result + checklist are saved in Room.
4. Result screen reads latest saved record from Room and displays it.

## Project Structure
- `app/src/main/java/com/darshan/arogyanidhi/model` - data models converted from Python data
- `app/src/main/java/com/darshan/arogyanidhi/data` - static scheme data + eligibility logic + repository
- `app/src/main/java/com/darshan/arogyanidhi/db` - Room entity/DAO/database
- `app/src/main/java/com/darshan/arogyanidhi/ui` - MVVM activities and viewmodels
- `app/src/main/res/layout` - XML layouts

## Run in Android Studio Emulator
1. Open Android Studio.
2. Select **Open** and choose `AndroidApp` folder.
3. Let Gradle sync complete.
4. Create or start an emulator.
5. Run app module `app`.

No backend, PostgreSQL, or API calls are required.
# Arogya-Nidhi
# Arogya-nidhi
