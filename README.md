# Deadline Tracker

A small Java desktop app for writing down deadlines, keeping them sorted soonest-first, and remembering them between runs.

## The Problem

This project is a testament to my own mishaps and my pathway toward greater accountability. I ended up asking myself what I really needed in order to stay on top of deadlines and prioritize tasks so I can feel the most productive. Not exactly a real world problem in a sense but it is worth noting that the project stems from a place of self improvement. This semester has been turbulent for me outside of school as well as within so initially I asked myself what was within my control that I could change. It turns out I wanted one simple window where I could type a task and its due date, always see the soonest one at the top, and not lose everything when I closed the program.

## How It Works

The app is one Java class that builds a Swing window with a text box for the task, a text box for the due date, an **Add** button, a numbered list of deadlines, and a **Delete** box and button.

- **Adding:** the date is checked with `LocalDate.parse`, so made-up dates like `2026-02-40` are rejected. Each deadline is stored as a line of text with the date first, like `2026-12-05   Final project video`.
- **Sorting:** dates in `YYYY-MM-DD` format sort correctly as plain text, so sorting the lines alphabetically puts the soonest deadline first.
- **Saving:** every time the list changes, it is written to `deadlines.txt`. When the program starts, it reads that file back, so your deadlines are still there after you close the window.
- **Deleting:** type the number shown next to a deadline and click **Delete**.
- **Scrolling:** the list is inside a scroll pane, so long lists can be scrolled instead of being cut off.

All three actions (load, add, delete) go through one `update()` method that sorts, displays and saves the list, so that logic only exists in one place.

![System diagram](diagram.png)

## Tech Stack

- **Language:** Java (11 or newer)
- **Libraries:** Java standard library only: Swing (`javax.swing`) for the window, `java.time.LocalDate` for date checking, `java.nio.file` for reading and writing the save file
- **External tools:** Git and GitHub
- **Data storage:** a plain text file, `deadlines.txt`, one deadline per line

## Setup

1. Install Java 11 or newer. Check with:
   ```
   java -version
   ```
2. Clone the repo and go into it:
   ```
   git clone https://github.com/NS18960/deadline-tracker.git
   cd deadline-tracker
   ```
3. Compile and run:
   ```
   javac DeadlineTracker.java
   java DeadlineTracker
   ```

`deadlines.txt` is created in the folder you run the program from. Always run it from the same folder, or it will look like your deadlines disappeared.

### Example

Input (typed into the window):

| Task | Due |
|---|---|
| Final project video | 2026-12-05 |
| Math homework 10 | 2026-12-01 |

Output (shown in the list, soonest first):

```
1. 2026-12-01   Math homework 10
2. 2026-12-05   Final project video
```

Typing `1` in the delete box and clicking **Delete** leaves:

```
1. 2026-12-05   Final project video
```

Typing a date like `Dec 5` shows the message *"Please type the date like 2026-12-05."* Typing a number that isn't on the list shows *"Please type a number from the list."*

![Deadline Tracker running](screenshot.png)

## Roadmap

**MVP**
- [x] Window with task and date boxes and an Add button
- [x] Reject dates that aren't real
- [x] Show deadlines sorted soonest-first

**Schedule**
- [x] Save deadlines to a file so they stay after the program closes, and delete saved deadlines (built on the `save-and-delete` branch and merged into `main`)

**What changed from the plan:** the GUI was originally a Schedule feature, but I built it as part of the MVP. Saving and deleting deadlines became the Schedule feature instead.

**Future ideas**
- [ ] Show how many days are left for each deadline
- [ ] Highlight overdue deadlines
- [ ] Edit an existing deadline instead of deleting and re-adding it

## Demo

[Video walkthrough](PASTE-YOUR-UNLISTED-YOUTUBE-LINK-HERE)
