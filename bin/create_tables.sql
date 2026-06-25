-- Drop tables in reverse dependency order
DROP TABLE IF EXISTS reports CASCADE;
DROP TABLE IF EXISTS recommendations CASCADE;
DROP TABLE IF EXISTS certificates CASCADE;
DROP TABLE IF EXISTS progress CASCADE;
DROP TABLE IF EXISTS quiz_results CASCADE;
DROP TABLE IF EXISTS questions CASCADE;
DROP TABLE IF EXISTS assessments CASCADE;
DROP TABLE IF EXISTS enrollments CASCADE;
DROP TABLE IF EXISTS course_prerequisites CASCADE;
DROP TABLE IF EXISTS courses CASCADE;
DROP TABLE IF EXISTS students CASCADE;
DROP TABLE IF EXISTS users CASCADE;

-- Create tables
CREATE TABLE users (
    user_id SERIAL PRIMARY KEY,
    username VARCHAR(50) UNIQUE NOT NULL,
    password VARCHAR(50) NOT NULL,
    role VARCHAR(20) NOT NULL
);

CREATE TABLE students (
    student_id VARCHAR(20) PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL,
    skill_level VARCHAR(50) NOT NULL,
    username VARCHAR(50) UNIQUE REFERENCES users(username) ON DELETE CASCADE
);

CREATE TABLE courses (
    course_id SERIAL PRIMARY KEY,
    course_name VARCHAR(100) NOT NULL,
    duration INT NOT NULL,
    level VARCHAR(50) NOT NULL
);

CREATE TABLE course_prerequisites (
    course_id INT REFERENCES courses(course_id) ON DELETE CASCADE,
    prerequisite_id INT REFERENCES courses(course_id) ON DELETE CASCADE,
    PRIMARY KEY (course_id, prerequisite_id)
);

CREATE TABLE enrollments (
    enrollment_id SERIAL PRIMARY KEY,
    student_id VARCHAR(20) REFERENCES students(student_id) ON DELETE CASCADE,
    course_id INT REFERENCES courses(course_id) ON DELETE CASCADE,
    status VARCHAR(20) NOT NULL DEFAULT 'ENROLLED',
    UNIQUE (student_id, course_id)
);

CREATE TABLE assessments (
    assessment_id SERIAL PRIMARY KEY,
    course_id INT UNIQUE REFERENCES courses(course_id) ON DELETE CASCADE,
    title VARCHAR(100) NOT NULL,
    max_marks INT NOT NULL
);

CREATE TABLE questions (
    question_id SERIAL PRIMARY KEY,
    assessment_id INT REFERENCES assessments(assessment_id) ON DELETE CASCADE,
    question_text TEXT NOT NULL,
    option1 VARCHAR(255) NOT NULL,
    option2 VARCHAR(255) NOT NULL,
    option3 VARCHAR(255) NOT NULL,
    option4 VARCHAR(255) NOT NULL,
    correct_answer INT NOT NULL
);

CREATE TABLE quiz_results (
    result_id SERIAL PRIMARY KEY,
    student_id VARCHAR(20) REFERENCES students(student_id) ON DELETE CASCADE,
    course_id INT REFERENCES courses(course_id) ON DELETE CASCADE,
    score INT NOT NULL,
    percentage DOUBLE PRECISION NOT NULL,
    UNIQUE (student_id, course_id)
);

CREATE TABLE progress (
    progress_id SERIAL PRIMARY KEY,
    student_id VARCHAR(20) REFERENCES students(student_id) ON DELETE CASCADE,
    course_id INT REFERENCES courses(course_id) ON DELETE CASCADE,
    progress_percentage DOUBLE PRECISION NOT NULL DEFAULT 0.0,
    UNIQUE (student_id, course_id)
);

CREATE TABLE certificates (
    certificate_id SERIAL PRIMARY KEY,
    student_id VARCHAR(20) REFERENCES students(student_id) ON DELETE CASCADE,
    course_id INT REFERENCES courses(course_id) ON DELETE CASCADE,
    certificate_path VARCHAR(255) NOT NULL,
    issue_date DATE NOT NULL DEFAULT CURRENT_DATE,
    UNIQUE (student_id, course_id)
);

CREATE TABLE recommendations (
    recommendation_id SERIAL PRIMARY KEY,
    student_id VARCHAR(20) REFERENCES students(student_id) ON DELETE CASCADE,
    recommended_course_id INT REFERENCES courses(course_id) ON DELETE CASCADE,
    recommendation_type VARCHAR(50) NOT NULL,
    UNIQUE (student_id, recommended_course_id)
);

CREATE TABLE reports (
    report_id SERIAL PRIMARY KEY,
    report_name VARCHAR(100) NOT NULL,
    report_type VARCHAR(50) NOT NULL,
    generated_date DATE NOT NULL DEFAULT CURRENT_DATE
);

-- Seed Initial Data
-- Admin Account
INSERT INTO users (username, password, role) VALUES ('admin', 'admin123', 'ADMIN');

-- Student Accounts
INSERT INTO users (username, password, role) VALUES ('s101_user', 'student123', 'STUDENT');
INSERT INTO users (username, password, role) VALUES ('s102_user', 'student123', 'STUDENT');

-- Student Profiles
INSERT INTO students (student_id, name, email, skill_level, username) 
VALUES ('S101', 'Dhanasree', 'dhanasree@skillbridge.com', 'Beginner', 's101_user');
INSERT INTO students (student_id, name, email, skill_level, username) 
VALUES ('S102', 'Sangeetha', 'sangeetha@skillbridge.com', 'Intermediate', 's102_user');

-- Courses
INSERT INTO courses (course_name, duration, level) VALUES ('Java Programming', 30, 'Beginner');
INSERT INTO courses (course_name, duration, level) VALUES ('Object Oriented Programming', 25, 'Beginner');
INSERT INTO courses (course_name, duration, level) VALUES ('Data Structures', 45, 'Intermediate');
INSERT INTO courses (course_name, duration, level) VALUES ('Algorithms', 40, 'Advanced');
INSERT INTO courses (course_name, duration, level) VALUES ('Artificial Intelligence', 50, 'Advanced');

-- Prerequisites
-- Java (1) and OOP (2) are prerequisites for Data Structures (3)
INSERT INTO course_prerequisites (course_id, prerequisite_id) VALUES (3, 1);
INSERT INTO course_prerequisites (course_id, prerequisite_id) VALUES (3, 2);
-- Data Structures (3) is prerequisite for Algorithms (4)
INSERT INTO course_prerequisites (course_id, prerequisite_id) VALUES (4, 3);
-- Algorithms (4) is prerequisite for Artificial Intelligence (5)
INSERT INTO course_prerequisites (course_id, prerequisite_id) VALUES (5, 4);

-- Assessments (Quizzes)
INSERT INTO assessments (course_id, title, max_marks) VALUES (1, 'Java Quiz', 100);
INSERT INTO assessments (course_id, title, max_marks) VALUES (2, 'OOP Quiz', 100);
INSERT INTO assessments (course_id, title, max_marks) VALUES (3, 'DSA Quiz', 100);
INSERT INTO assessments (course_id, title, max_marks) VALUES (4, 'Algorithms Quiz', 100);
INSERT INTO assessments (course_id, title, max_marks) VALUES (5, 'AI Quiz', 100);

-- Questions
-- Java Programming Quiz (Course 1)
INSERT INTO questions (assessment_id, question_text, option1, option2, option3, option4, correct_answer)
VALUES (1, 'Which of the following is NOT a Java access modifier?', 'public', 'internal', 'protected', 'private', 2);
INSERT INTO questions (assessment_id, question_text, option1, option2, option3, option4, correct_answer)
VALUES (1, 'Which component is responsible for running bytecode?', 'JVM', 'JDK', 'JRE', 'Compiler', 1);

-- OOP Quiz (Course 2)
INSERT INTO questions (assessment_id, question_text, option1, option2, option3, option4, correct_answer)
VALUES (2, 'Which OOP concept represents code reusability?', 'Abstraction', 'Encapsulation', 'Inheritance', 'Polymorphism', 3);
INSERT INTO questions (assessment_id, question_text, option1, option2, option3, option4, correct_answer)
VALUES (2, 'What is wrapping data and methods into a single unit called?', 'Inheritance', 'Encapsulation', 'Abstraction', 'Polymorphism', 2);

-- DSA Quiz (Course 3)
INSERT INTO questions (assessment_id, question_text, option1, option2, option3, option4, correct_answer)
VALUES (3, 'Which data structure uses FIFO (First In First Out)?', 'Stack', 'Queue', 'Tree', 'Graph', 2);
INSERT INTO questions (assessment_id, question_text, option1, option2, option3, option4, correct_answer)
VALUES (3, 'What is the worst-case time complexity of searching in a binary search tree?', 'O(1)', 'O(log N)', 'O(N)', 'O(N log N)', 3);

-- Algorithms Quiz (Course 4)
INSERT INTO questions (assessment_id, question_text, option1, option2, option3, option4, correct_answer)
VALUES (4, 'Which sorting algorithm has a worst-case time complexity of O(N^2)?', 'Merge Sort', 'Quick Sort', 'Heap Sort', 'Radix Sort', 2);
INSERT INTO questions (assessment_id, question_text, option1, option2, option3, option4, correct_answer)
VALUES (4, 'What algorithm is used to find the shortest path in a weighted graph?', 'Kruskal', 'Prim', 'Dijkstra', 'Floyd-Warshall', 3);

-- AI Quiz (Course 5)
INSERT INTO questions (assessment_id, question_text, option1, option2, option3, option4, correct_answer)
VALUES (5, 'What does NLP stand for in Artificial Intelligence?', 'Natural Language Processing', 'Neural Logical Programming', 'Network Link Protocol', 'Numerical Linear Prediction', 1);
INSERT INTO questions (assessment_id, question_text, option1, option2, option3, option4, correct_answer)
VALUES (5, 'Which of the following is a machine learning algorithm?', 'BFS', 'DFS', 'Random Forest', 'Merge Sort', 3);