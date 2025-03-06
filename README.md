# Ash Task Manager - User Guide

## Introduction
Ash is a simple command-line task manager that allows users to create and manage tasks efficiently. Users can add, list, mark, unmark, delete, and find tasks.

---

## Features

- **Add Tasks**: Create To-Do, Deadline, and Event tasks.
- **List Tasks**: View all added tasks.
- **Mark/Unmark Tasks**: Mark tasks as completed or incomplete.
- **Delete Tasks**: Remove tasks from the list.
- **Find Tasks**: Search for tasks by keyword.
- **Persistent Storage**: Saves tasks to `tasks.txt` automatically.

---

## Getting Started
### Prerequisites
Ensure you have Java installed (JDK 17 or higher).

### Running the Application
1. Clone this repository:
   ```sh
   git clone https://github.com/yourusername/Ash-TaskManager.git
   ```
2. Navigate to the project directory:
   ```sh
   cd Ash-TaskManager
   ```
3. Compile and run the program:
   ```sh
   javac -d out src/ash/ui/*.java
   java -cp out ash.ui.Ash
   ```

---

## Commands
### 1. `todo <task>`
Adds a new To-Do task.

**Example:**
```
todo Buy groceries
```
**Output:**
```
Got it, I have added this task:
[T][ ] Buy groceries
Now you have X tasks in the list.
```

### 2. `deadline <task> /by <date>`
Adds a Deadline task with a due date.

**Example:**
```
deadline Submit assignment /by 10pm
```
**Output:**
```
Got it, I have added this task:
[D][ ] Submit assignment (by: 10pm)
Now you have X tasks in the list.
```

### 3. `event <task> /from <start> /to <end>`
Adds an Event task with a start and end time.

**Example:**
```
event Team meeting /from 3pm /to 5pm
```
**Output:**
```
Got it, I have added this task:
[E][ ] Team meeting (from: 3pm to: 5pm)
Now you have X tasks in the list.
```

### 4. `list`
Lists all current tasks.

**Example:**
```
list
```
**Output:**
```
1.[T][ ] Buy groceries
2.[D][ ] Submit assignment (by: 10pm)
3.[E][ ] Team meeting (from: 3pm to: 5pm)
```

### 5. `mark <task_number>`
Marks a task as completed.

**Example:**
```
mark 1
```
**Output:**
```
Nice! I've marked this task as done:
[T][X] Buy groceries
```

### 6. `unmark <task_number>`
Marks a task as incomplete.

**Example:**
```
unmark 1
```
**Output:**
```
OK, I've unmarked this task:
[T][ ] Buy groceries
```

### 7. `delete <task_number>`
Deletes a task.

**Example:**
```
delete 2
```
**Output:**
```
Noted. I've removed this task:
[D][ ] Submit assignment (by: 10pm)
```

### 8. `find <keyword>`
Finds and lists tasks that contain the keyword.

**Example:**
```
find groceries
```
**Output:**
```
1.[T][ ] Buy groceries
```

### 9. `Bye`
Exits the application and saves tasks.

---

## File Storage
All tasks are saved to `tasks.txt`. The format follows:
```
T|0|Buy groceries
D|0|Submit assignment|10pm
E|0|Team meeting|3pm|5pm
```
- `T` - To-Do
- `D` - Deadline
- `E` - Event
- `0/1` - Completion status (0 = Not Done, 1 = Done)

---

## Contributing
1. Fork the repository.
2. Create a new branch (`git checkout -b feature-branch`).
3. Commit your changes (`git commit -m "Added new feature"`).
4. Push to the branch (`git push origin feature-branch`).
5. Open a Pull Request.

---

## Contact
For questions or issues, open an issue in the repository or contact the developer at `akaashdhayalan243@example.com`.

---

