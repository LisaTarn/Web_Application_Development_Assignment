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

Domain Model:

**Entities:** Instructor, Course, Assignment, Student, Enrollment,
Assignment, Submission, Grade

**ERD Diagram:**

![](C:\Web Application Development\Assignment 0\images/media/image1.jpg){width="6.5in"
height="5.0in"}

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

![](C:\Web Application Development\Assignment 0\images/media/image2.png){width="6.5in"
height="3.120138888888889in"}

My Courses Page:

![](C:\Web Application Development\Assignment 0\images/media/image3.png){width="6.5in"
height="3.69375in"}

Create New Course Page:

![](C:\Web Application Development\Assignment 0\images/media/image4.png){width="6.5in"
height="3.870833333333333in"}

Login Page:

![](C:\Web Application Development\Assignment 0\images/media/image5.png){width="6.5in"
height="2.879166666666667in"}

### 
