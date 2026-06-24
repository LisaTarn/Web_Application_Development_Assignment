# **CPAN-228 Web Application Development**

## Assignment 0

## Group Name: CodeCrafters

## Developers:

Kirandeep Kaur: A Computer Programming student passionate about software
development, web technologies, and continuously learning new technical
skills.

Lisa Tarnow: Computer Programming student at Humber who used to manage
fitness programs---now I just lift code instead of weights.

Maheen Khan: An aspiring software and data professional currently
studying Computer Science, with an interest in programming, analytics,
and continuous learning

## Category: 

Category 2: Online Learning Platform

Why we chose it: An online learning platform is straightforward to
implement and has plenty of features to work with throughout the various
deliverables.

Project Description:

The Online Learning Platform is a web‑based educational system designed
to support modern digital learning environments by enabling instructors
to create and manage courses while allowing students to enroll, complete
assignments, and track their academic progress. The platform focuses on
delivering a streamlined, user‑friendly experience that supports complex
user hierarchies, secure data handling, and dynamic state management.

At its core, the system revolves around five primary domain entities:
Course, Student, Instructor, Assignment, and Grade. These entities work
together to model real‑world academic workflows. Instructors can build
structured courses, upload assignments, and evaluate student
submissions, while students can browse available courses, enroll, submit
work, and monitor their grades over time.

The platform includes essential application screens such as a Login
Page, a personalized Home/Dashboard, List Views for browsing courses and
assignments, and Create Courses for adding new content. The dashboard
adapts based on user role, providing instructors with course management
tools and students with progress tracking and upcoming deadlines. List
views offer searchable, organized tables for courses, assignments, and
grades, while create new courses allow instructors to easily build new
courses or assignments through clean, guided input fields.

## How to Run This Spring Boot Project

To run this Spring Boot application locally, ensure you have Java 17 or higher, Maven, and IntelliJ IDEA Community Edition installed. You may clone the repository using Git or download it as a ZIP from GitHub. After obtaining the project, open IntelliJ, go to File → Open, and select the project folder. IntelliJ will automatically import the Maven configuration and download all required dependencies; wait for indexing to complete before continuing.

Once the project is open, you can run the application in two ways. The first is through IntelliJ: navigate to the main class located in `src/main/java/.../Application.java` (or whichever class contains the `main()` method annotated with `@SpringBootApplication`) and click the green Run arrow beside the method. IntelliJ will start the embedded Spring Boot server automatically. The second option is to run the project from the terminal: open a terminal inside the project directory and execute `mvn spring-boot:run`. Maven will build the project and start the application.

When the server is running, open your browser and go to `http://localhost:8080` to access the application. If your project includes additional endpoints, features, or a login page (for example, if Spring Security is enabled), they will be available from this base URL. To stop the application, click the red Stop button in IntelliJ or press `Ctrl + C` in the terminal.

Before running the project, ensure any required configuration—such as database settings in `application.properties` or `application.yml`—is correctly set up. If the project uses an in‑memory database like H2, no additional setup is required. If it uses MySQL or PostgreSQL, ensure the database is running and credentials match your configuration. Once everything is set, the application will run smoothly using either IntelliJ or the command line.

Domain Model:

**Entities:** Instructor, Course, Assignment, Student, Enrollment,
Assignment, Submission, Grade

**ERD Diagram:**

![](images/media/image1.jpg)

**Entity Attributes:**

**Instructor:** instructorID, firstName, lastName, email, password

**Course:** courseID, title, instructorID

**Student:** studentID, firstName, lastName, email, password, dateJoined

**Enrollment:** enrollmentID, studentID, courseID, enrolledAt, progress,
status

**Assignment:** assignmentID, courseID, title, instructions, dueDate,
maxPoints

**Submission:** submissionID, assignmentID, studentID, submittedAT,
status

**Grade:** gradeID, submissionID, score, feedback, gradedAt, gradedBy

WireFrame:

HomePage:

![](images/media/image2.png)

My Courses Page:

![](images/media/image3.png)

Create New Course Page:

![](images/media/image4.png)

Login Page:

![](images/media/image5.png)
### 
