# Hostel Allocation System

A simple Java Swing desktop application for managing hostel rooms and assigning students to available beds.

## Features

- Add rooms with a room number and bed capacity
- Register students
- Assign a student to a selected room
- Prevent assignments to full rooms
- Vacate a student from an assigned room
- Display room occupancy and available beds

The application starts with sample rooms and students for demonstration.

## Requirements

- Java Development Kit (JDK) 8 or newer
- A graphical desktop environment that supports Java Swing

## Run

From the project directory, compile and run the application:

```bash
javac HostelSystem.java
java HostelSystem
```

In Visual Studio Code, the repository also provides a **Run HostelSystem** task.

## Usage

1. **Add a room:** Enter a room number and bed capacity, then select **Add Room**.
2. **Register a student:** Enter the registration number and student name, then select **Register**.
3. **Assign a room:** Select one room and one student, then choose **Assign to Selected Room**.
4. **Vacate a room:** Select an assigned student, then choose **Vacate Room**.

Rooms and students are stored only in memory. Changes are reset when the application closes.
