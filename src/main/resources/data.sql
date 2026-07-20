------------------------------------------------------------
-- COURSES
------------------------------------------------------------
INSERT INTO course (title, category, level, duration_hours, instructor_name, created_at)
VALUES ('Intro to Java', 'Programming', 'Beginner', 20, 'Lisa Tarnow', CURRENT_TIMESTAMP);

INSERT INTO course (title, category, level, duration_hours, instructor_name, created_at)
VALUES ('Data Analytics Fundamentals', 'Data', 'Beginner', 15, 'Eli Shevciw', CURRENT_TIMESTAMP);

INSERT INTO course (title, category, level, duration_hours, instructor_name, created_at)
VALUES ('Advanced Spring Boot', 'Programming', 'Advanced', 40, 'Sara Connor', CURRENT_TIMESTAMP);

INSERT INTO course (title, category, level, duration_hours, instructor_name, created_at)
VALUES ('UX Design Basics', 'Design', 'Intermediate', 12, 'Alex Smith', CURRENT_TIMESTAMP);

INSERT INTO course (title, category, level, duration_hours, instructor_name, created_at)
VALUES ('Business Strategy 101', 'Business', 'Beginner', 10, 'Jordan Lee', CURRENT_TIMESTAMP);

------------------------------------------------------------
-- ASSIGNMENTS (H2 requires DATEADD + single-row inserts)
------------------------------------------------------------

-- Course 1: Intro to Java
INSERT INTO assignment (title, instructions, due_date, max_points, course_id)
VALUES ('Java Variables & Data Types',
        'Explain primitive vs reference types.',
        DATEADD('DAY', 7, CURRENT_DATE),
        10,
        1);

INSERT INTO assignment (title, instructions, due_date, max_points, course_id)
VALUES ('Java Loops',
        'Write examples of for, while, and do-while loops.',
        DATEADD('DAY', 10, CURRENT_DATE),
        15,
        1);

-- Course 2: Data Analytics Fundamentals
INSERT INTO assignment (title, instructions, due_date, max_points, course_id)
VALUES ('Data Cleaning Basics',
        'Describe how to clean CSV data using Python or Excel.',
        DATEADD('DAY', 5, CURRENT_DATE),
        20,
        2);

INSERT INTO assignment (title, instructions, due_date, max_points, course_id)
VALUES ('Exploratory Data Analysis',
        'Perform EDA on a dataset and summarize key insights.',
        DATEADD('DAY', 12, CURRENT_DATE),
        25,
        2);

-- Course 3: Advanced Spring Boot
INSERT INTO assignment (title, instructions, due_date, max_points, course_id)
VALUES ('Spring Boot Controllers',
        'Create a REST controller with GET and POST endpoints.',
        DATEADD('DAY', 14, CURRENT_DATE),
        25,
        3);

INSERT INTO assignment (title, instructions, due_date, max_points, course_id)
VALUES ('Spring Security Basics',
        'Implement basic authentication using Spring Security.',
        DATEADD('DAY', 21, CURRENT_DATE),
        30,
        3);

-- Course 4: UX Design Basics
INSERT INTO assignment (title, instructions, due_date, max_points, course_id)
VALUES ('Wireframing Fundamentals',
        'Create wireframes for a mobile app using Figma.',
        DATEADD('DAY', 6, CURRENT_DATE),
        15,
        4);

INSERT INTO assignment (title, instructions, due_date, max_points, course_id)
VALUES ('User Research Report',
        'Interview 3 users and summarize findings.',
        DATEADD('DAY', 11, CURRENT_DATE),
        20,
        4);

-- Course 5: Business Strategy 101
INSERT INTO assignment (title, instructions, due_date, max_points, course_id)
VALUES ('SWOT Analysis',
        'Perform a SWOT analysis for a real company.',
        DATEADD('DAY', 8, CURRENT_DATE),
        15,
        5);

INSERT INTO assignment (title, instructions, due_date, max_points, course_id)
VALUES ('Market Positioning',
        'Explain how a brand positions itself in the market.',
        DATEADD('DAY', 13, CURRENT_DATE),
        20,
        5);

------------------------------------------------------------
-- SAMPLE SUBMISSIONS
------------------------------------------------------------

INSERT INTO submissions (assignment_id, student_name, text_response, file_url, grade, feedback, submitted_at)
VALUES (1, 'Alice Johnson', 'Primitive types include int, double, boolean...', NULL, NULL, NULL, CURRENT_TIMESTAMP);

INSERT INTO submissions (assignment_id, student_name, text_response, file_url, grade, feedback, submitted_at)
VALUES (1, 'Bob Martin', 'Reference types include objects, arrays...', NULL, NULL, NULL, CURRENT_TIMESTAMP);

INSERT INTO submissions (assignment_id, student_name, text_response, file_url, grade, feedback, submitted_at)
VALUES (2, 'Charlie Kim', 'for loop example: for(int i=0; i<10; i++)...', NULL, NULL, NULL, CURRENT_TIMESTAMP);

INSERT INTO submissions (assignment_id, student_name, text_response, file_url, grade, feedback, submitted_at)
VALUES (3, 'Dana Lee', 'Cleaned CSV using Python pandas...', NULL, NULL, NULL, CURRENT_TIMESTAMP);

INSERT INTO submissions (assignment_id, student_name, text_response, file_url, grade, feedback, submitted_at)
VALUES (5, 'Emily Stone', 'Created REST controller with GET/POST...', NULL, NULL, NULL, CURRENT_TIMESTAMP);
