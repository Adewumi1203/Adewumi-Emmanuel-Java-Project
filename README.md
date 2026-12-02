# Java Timetable Scheduling System

## Project Overview

The **Java Timetable Scheduling System** is a simple desktop application
developed using Java Swing. It helps users organize and manage
university course timetables by displaying scheduled courses according
to the selected day of the week.

The application provides a graphical user interface that allows users to
view, add, and delete courses, making timetable management easier and
more organized.

## Features

-   **Day Selection:** Select a particular day to view its timetable.
-   **View Timetable:** Displays courses scheduled for the selected day.
-   **Add Courses:** Add new courses to the timetable.
-   **Delete Courses:** Remove unwanted courses from the timetable.
-   **Conflict Checking:** Checks for lecturer and venue scheduling
    conflicts when adding courses.
-   **CSV Export:** Export timetable records into a CSV file that can be
    opened with Microsoft Excel.
-   **Print Timetable:** Print the displayed timetable or save it as a
    PDF using the system's print options.
-   **Fixed Scheduling Hours:** Uses different operating hours for
    weekdays and Fridays.

## Technologies Used

-   **Programming Language:** Java
-   **GUI Framework:** Java Swing
-   **Development Environment:** Any Java-compatible IDE or Windows
    Command Prompt
-   **Data Display:** Java JTable
-   **File Export:** CSV

## Timetable Schedule

The application follows these scheduling hours:

  Day         Operating Hours
  ----------- --------------------
  Monday      7:00 AM -- 6:00 PM
  Tuesday     7:00 AM -- 6:00 PM
  Wednesday   7:00 AM -- 6:00 PM
  Thursday    7:00 AM -- 6:00 PM
  Friday      7:00 AM -- 1:00 PM

## Requirements

To run this application, you need:

-   Java Development Kit (JDK) installed.
-   A computer running Windows, Linux, or macOS.
-   A Java-compatible environment.

## Installation and Setup

### 1. Clone the Repository

Open your terminal or Command Prompt and run the following command,
replacing the URL with your GitHub repository's HTTPS URL:

``` bash
git clone https://github.com/YOUR-USERNAME/YOUR-REPOSITORY.git
```

### 2. Open the Project Folder

Change into the folder created when you cloned the repository. For
example:

``` bash
cd "CLASS JAVA"
```

### 3. Compile the Java File

``` bash
javac TimetableApp.java
```

### 4. Run the Application

``` bash
java TimetableApp
```

## How to Use the Application

1.  Launch the application.
2.  Select a day from the day selection dropdown.
3.  View the courses scheduled for that day.
4.  Use the **Add Course** option to add a new course.
5.  Select a course and use **Delete Course** to remove it.
6.  Use the CSV export option to save timetable records.
7.  Use the print option to print or save the timetable as a PDF.

## Project Structure

``` text
Timetable-Scheduling-System/
│
├── TimetableApp.java
└── README.md
```

## Limitations

-   Timetable records are not stored in a database.
-   Changes may be lost when the application is closed.
-   The application is designed as a simple desktop timetable management
    system.
-   CSV export is provided for saving timetable records externally.

## Future Improvements

Possible improvements include:

-   Adding database storage for permanent records.
-   Introducing user login and authentication.
-   Improving automatic timetable scheduling.
-   Adding more advanced scheduling and conflict detection.
-   Providing a more detailed timetable management interface.

## Author

**Adewumi King Emmanuel**

**Course:** Information Technology\
**Level:** 300 Level

## License

This project is intended for educational purposes. You may modify and
improve it for learning and development.
