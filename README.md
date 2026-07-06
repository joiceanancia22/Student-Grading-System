# Student-Grading-System
The Student Grading System is an automated platform designed to simplify the management of student records and grades in educational institutions. This Java-based system streamlines administrative tasks, minimizes human error, and ensures secure, role-based access to data, enhancing academic transparency and user experience.

### Features
Role-Based Access: Different dashboards for Admin, Faculty, and Student roles with functionalities specific to each user type.

Secure Login: Validates institutional email and requires role-specific passwords for login.

Grade Management: Faculty can set, view, and update student grades; students can view grades and request revaluation if eligible.

Revaluation Requests: Students can apply for revaluation of grades, and faculty can review and process these requests.

File-Based Storage: Uses files to store login and grade information, ensuring data integrity and persistence.

### Packages and Classes
#### Model Package (com.sgs.studentgradingsystem.model)
User: Abstract superclass for shared attributes and methods.

Admin: Admin dashboard with functions to add/delete faculty and students and view all records.

Faculty: Faculty dashboard for setting grades, viewing grades, and handling revaluation requests.

Student: Student dashboard to view profile, grades, and request grade revaluation.

RevaluationRequest: Tracks revaluation request details, including course, current grade, and requested grade.

#### Utility Package (com.sgs.studentgradingsystem.utils)
InputValidator: Utility class for input validation (email, password, DOB).

Logger: Logs user login details for security auditing.

#### Main Package (com.sgs.studentgradingsystem.main)
MainSystem: Manages the core application flow, initializing the system, handling logins, and storing data.

### Technologies Used
Programming Language: Java

File-Based Storage: Used for data persistence (future upgrades may include database integration).

OOP Concepts: Includes Encapsulation, Inheritance, Polymorphism, Abstraction, and Composition.

### How to Run the Project
Clone this repository and open it in your IDE.

Compile the project and run the MainSystem class.

Follow the prompts on the console to log in and use the system.

### Future Enhancements
GUI Integration: To enhance accessibility for non-technical users.

Database Storage: Shift to database management for larger data volumes.

Parent Access: Additional user role for parents to view student performance.

Analytics: Tools for performance tracking and identifying at-risk students.

### Submitted By
Moogambigai A (312237001027)

Joice Anancia (312237001020)
