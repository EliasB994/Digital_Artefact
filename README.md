<p align="center">
  <img src="assets/banner.png" alt="Alpine Banner" width="100%">
</p>

<h3 align="center">
  A simple Java note-taking app that stores your notes locally as Markdown.
</h3>

#
## Overview

Alpine is a note-taking app designed to be used as a TUI inside your preferred environment, whether that is your own default terminal, a built-in terminal window inside your IDE or something more fancy like Ghostty perhaps.

I built this begginer-intermediate Java program for my assignment: *6G4Z0044, Introduction to Programming, Digital Artefact*. The main focus of the project was to get down Java fundamentals, basic object-oriented programming and saving notes as readable `.md` files.

Why Markdown? – well, because It's plain text, so you can open your notes in any editor even without Alpine. I personally had a lot of fun pasting my notes into Obsidian notes as I tested out the markdown feature!

P.S. I actually started drafting this README in Alpine and moved to Obsidian to add some fine bits.

## Features

- Create notes with a title and content.
- View all your saved notes from a terminal menu.
- Edit a note by adding to it or replacing what's already there.
- Delete notes, with a confirmation prompt so nothing gets removed by accident.
- Notes save automatically to local Markdown files and load back in when Alpine starts.
- Input validation, including handling blank titles and note numbers that don't exist.

## Running Alpine

You'll need Java 17 or later and Maven.

Open a terminal in the project folder and run:

```
mvn compile
java -cp target/classes notesapp.Main
```

Alpine essentially creates a `notes/` folder if there isn't one already. Make sure you run it from the repo's root. Otherwise it will read and write notes in the wrong place.

## Example

At the start of the program, you will get a menu like this one below:

```
1. Create a new note
2. View all notes
3. Edit a note
4. Delete a note
5. Exit
```

If you create a note called `Java Revision`, it gets saved as `notes/Java Revision.md`:

```
# Java Revision

Learning about Java classes.
```

## Testing

You can run the JUnit 5 tests with:

```
mvn test
```

All four `Note` class tests passed on 15 December 2026, with 0 failures and 0 errors. They includ the constructor, the title getter, the content getter and the content setter. I also wrote manual test cases for the console and file saving, which you can find in [TestPlan.md](docs/testplan1.).

## Project structure

```
Digital_Artefact/
├── assets/
│   └── alpine-banner.png
├── docs/
│   └── TestPlan.md
├── src/notesapp/
│   ├── Main.java
│   ├── Note.java
│   └── FileNoteRepository.java
├── tests/notesapp/
│   └── NoteTest.java
├── notes/
├── pom.xml
└── README.md
```

## Design choices

I went with a console menu to keep the UI relatively simple. While the app is running, notes sit inside an `ArrayList<Note>`. `FileNoteRepository` handles reading and writing the Markdown files, so the saving logic stays separate from everything else.

The `Note` class keeps its fields private and uses getter and setter methods to access or update them. What's the point of that? – It's encapsulation, so nothing outside the class can change a note's data directly.

**Limitations:** Editing is line-based. Sadly, you can't really edit text directly like you would in a graphical editor, though I do look forward to continue working on Alpine in my own time and improve its features along the way.

Alpine also expects markdown files to follow its own saved-note format, so files written by other tools might not load properly, so perhaps don't load incredibly complex markdown notes from obsidian with complex formatting into the humble TUI app. Thank you and that is all.

#

<div align="center">

*Alpine. See you at the summit.*

</div>