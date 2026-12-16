# Alpine — Test Plan

**Module:** 6G4Z0044 Introduction to Programming  
**Application:** Alpine — Java Note-Taking Application  
**Testing methods:** Manual functional testing and JUnit 5 automated testing

## 1. Purpose

The purpose of this test plan is to verify that Alpine's main features work as intended, including creating, viewing, editing, deleting and saving Markdown notes. Testing also checks that the application handles invalid input without crashing.

## 2. Manual Functional Tests

| ID | Test / Input | Expected Result | Actual Result | Pass/Fail |
|---|---|---|---|---|
| T01 | Create a note titled `JavaTest` with content `Hello World` | Note is created and `JavaTest.md` appears in the notes folder | To be recorded | Pending |
| T02 | Select View Notes after creating `JavaTest` | The title and content are displayed correctly | To be recorded | Pending |
| T03 | Create a note with an empty title | Application rejects the title and requests another | To be recorded | Pending |
| T04 | Select Edit, choose a valid note and append `Extra text` | Original content remains and new text appears below it | To be recorded | Pending |
| T05 | Select Edit and replace content with `Updated text` | Previous content is replaced | To be recorded | Pending |
| T06 | Delete a note and confirm with `y` | The note disappears from the list and its Markdown file is deleted | To be recorded | Pending |
| T07 | Attempt to delete a note but enter `n` | Deletion is cancelled and the note remains | To be recorded | Pending |
| T08 | Enter a non-numeric note number such as `abc` | An error message appears without crashing the application | To be recorded | Pending |
| T09 | Enter an out-of-range note number such as `999` | Application rejects the selection | To be recorded | Pending |
| T10 | Create a note, exit Alpine and restart the program | Previously created note is loaded from the Markdown file | To be recorded | Pending |
| T11 | Edit a note, restart Alpine and view it | Edited content is retained | To be recorded | Pending |
| T12 | Delete a note, restart Alpine and view notes | Deleted note does not reappear | To be recorded | Pending |
| T13 | Select View Notes with no saved notes | Application displays its no-notes message | To be recorded | Pending |
| T14 | Enter an invalid main menu option such as `9` | Application reports invalid input and displays the menu again | To be recorded | Pending |

## 3. Automated Unit Tests — JUnit 5

JUnit tests were executed using Maven with the command `mvn test` on 15 December 2026.

| ID | Test Method | Expected Result | Actual Result | Pass/Fail |
|---|---|---|---|---|
| U01 | `testNoteCreation()` | Constructor stores title and content correctly | Both assertions passed | Pass |
| U02 | `testGetTitle()` | Returns the expected title | Assertion passed | Pass |
| U03 | `testGetContent()` | Returns the expected content | Assertion passed | Pass |
| U04 | `testSetContent()` | Updates the note's content | Assertion passed | Pass |

**JUnit execution results:**

- Tests run: 4
- Failures: 0
- Errors: 0
- Skipped: 0
- Maven result: BUILD SUCCESS