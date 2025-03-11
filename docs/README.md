# User Guide for Harry

## Introduction
Harry is a desktop chatbot application designed to help users manage tasks efficiently. It supports task management through a Command Line Interface (CLI) while providing a structured and intuitive user experience. Users can add, delete, and list tasks, including Todos, Deadlines, and Events. They can also find tasks through keywords or dates.

## Quick Start
1. Ensure you have Java 17 or above installed on your computer.
2. Download the latest Harry.jar file from GitHub Releases.
3. Move the file to your desired folder.
4. Open a command terminal, navigate to the folder, and run the application using:
   ```
   java -jar Harry.jar
   ```
5. A CLI window should appear, allowing you to start entering commands.

## Features

## Adding a Todo Task: `todo`
Adds a simple task with a description.
- Format: `todo TASK_DESCRIPTION`
- Example: `todo Buy groceries`

## Adding a Deadline Task: `deadline`
Adds a task with a due date.
- Format: `deadline TASK_DESCRIPTION /by YYYY-MM-DD HHmm`
- Example: `deadline Submit report /by 2025-03-10 2359`

## Adding an Event Task: `event`
Adds a task with a specific date and time.
- Format: `event TASK_DESCRIPTION /from YYYY-MM-DD HHmm /to YYYY-MM-DD HHmm`
- Example: `event Team meeting /from 2025-03-11 1400 /to 2025-03-11 1600`

## Listing All Tasks: `list`
Displays all tasks currently stored.
- Format: `list`

## Marking a Task as Done: `mark`
Marks a specified task as completed.
- Format: `mark TASK_INDEX`
    - Marks the task at the specified `TASK_INDEX`.
    - `TASK_INDEX` refers to the index number shown in the displayed `list`.
    - `TASK_INDEX` must be a positive integer 1, 2, 3, …
- Example: `mark 2`
    - `list` followed by `mark 2` marks the 2nd task in `list`.
    - `find food` followed by `mark 2` marks the 2nd task in `list`.

## Unmarking a Task: `unmark`
Marks a specified task as not completed.
- Format: `unmark TASK_INDEX`
    - Unmarks the task at the specified `TASK_INDEX`.
    - `TASK_INDEX` refers to the index number shown in the displayed `list`.
    - `TASK_INDEX` must be a positive integer 1, 2, 3, …
- Example: `unmark 2`
    - `list` followed by `unmark 2` unmarks the 2nd task in `list`.
    - `find food` followed by `unmark 2` unmarks the 2nd task in `list`.

## Deleting a Task: `delete`
Removes a specified task from the list.
- Format: `delete TASK_INDEX`
    - Deletes the task at the specified `TASK_INDEX`.
    - `TASK_INDEX` refers to the index number shown in the displayed `list`.
    - `TASK_INDEX` must be a positive integer 1, 2, 3, …
- Example: `delete 2`
    - `list` followed by `delete 2` deletes the 2nd task in `list`.
    - `find food` followed by `delete 2` deletes the 2nd task in `list`.

## Finding Tasks: `find`
Searches for tasks containing a specific keyword.
- Format: `find KEYWORD`
    - The search is case-insensitive. e.g. `food` will match `Food`
    - The order of the keywords matter. e.g. `eat food` will not match `food eat`.
- Example: `find report`

## Finding Tasks by Date: `findByDate`
Searches for tasks occurring on a specific date.
- Format: `findByDate YYYY-MM-DD`
- Example: `findByDate 2025-03-12`

## Exiting the Program: `bye`
Closes the application.
- Format: `bye`

## Data Storage
Harry automatically saves tasks to a local file (data/harry.txt). The data persists between sessions.

## FAQ
### Q: How do I transfer my task list to another computer?

A: Copy the data/harry.txt file from your existing computer and place it in the same directory as Harry.jar on the new computer.

### Q: What happens if I delete the data file?

A: A new empty task list will be created when you restart the application.


### __Note:__ Commands must follow the exact format specified to be recognized.

| Command      | Format                                                              | Example                                                        |
|--------------|---------------------------------------------------------------------|----------------------------------------------------------------|
| `todo`       | `todo TASK_DESCRIPTION`                                             | `todo Buy groceries`                                           |
| `deadline`   | `deadline TASK_DESCRIPTION /by YYYY-MM-DD HHmm`                     | `deadline Submit report /by 2025-03-10 2359`                   |
| `event`      | `event TASK_DESCRIPTION /from YYYY-MM-DD HHmm /to YYYY-MM-DD HHmm`  | `event Team meeting /from 2025-03-11 1400 /to 2025-03-11 1600` |
| `list`       | `list`                                                              | `list`                                                         |
| `mark`       | `mark TASK_INDEX`                                                   | `mark 2`                                                       |
| `unmark`     | `unmark TASK_INDEX`                                                 | `unmark 2`                                                     |
| `delete`     | `delete TASK_INDEX`                                                 | `delete 2`                                                     |
| `find`       | `find KEYWORD`                                                      | `find report`                                                  |
| `findByDate` | `findByDate YYYY-MM-DD`                                             | `findByDate 2025-03-12`                                        |
| `bye`        | `bye`                                                               | `bye`                                                          |

Ensure that you follow the correct command formats for a smooth experience!