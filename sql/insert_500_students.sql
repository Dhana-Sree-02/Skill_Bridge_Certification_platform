-- SQL Script to generate 500 student records, add 5 new courses, and assign course interactions

BEGIN;

-- 1. Insert 5 new courses
INSERT INTO courses (course_name, duration, level) VALUES ('Web Development', 35, 'Beginner');
INSERT INTO courses (course_name, duration, level) VALUES ('Database Systems', 30, 'Intermediate');
INSERT INTO courses (course_name, duration, level) VALUES ('Machine Learning', 48, 'Advanced');
INSERT INTO courses (course_name, duration, level) VALUES ('Cloud Computing', 28, 'Intermediate');
INSERT INTO courses (course_name, duration, level) VALUES ('Cybersecurity Essentials', 20, 'Beginner');

-- 2. Insert 500 student users
INSERT INTO users (username, password, role)
SELECT
    'student' || gs,
    'pass' || gs,
    'STUDENT'
FROM generate_series(1, 500) gs;

-- 3. Insert 500 student profiles
INSERT INTO students (student_id, name, email, skill_level, username)
SELECT
    'S1' || LPAD(gs::text, 3, '0'), -- S1001 to S1500
    'Student ' || gs,
    'student' || gs || '@skillbridge.com',
    CASE (gs % 3)
        WHEN 0 THEN 'Beginner'
        WHEN 1 THEN 'Intermediate'
        ELSE 'Advanced'
    END,
    'student' || gs
FROM generate_series(1, 500) gs;

-- 4. Enrollments & Progress for Course 1 (Java Programming)
-- Assigned to students where gs % 2 = 0
INSERT INTO enrollments (student_id, course_id, status)
SELECT 
    'S1' || LPAD(gs::text, 3, '0'),
    1,
    CASE WHEN ((gs * 17) % 101) = 100 THEN 'COMPLETED' ELSE 'ENROLLED' END
FROM generate_series(1, 500) gs
WHERE gs % 2 = 0;

INSERT INTO progress (student_id, course_id, progress_percentage)
SELECT 
    'S1' || LPAD(gs::text, 3, '0'),
    1,
    ((gs * 17) % 101)::double precision
FROM generate_series(1, 500) gs
WHERE gs % 2 = 0;

INSERT INTO quiz_results (student_id, course_id, score, percentage)
SELECT 
    'S1' || LPAD(gs::text, 3, '0'),
    1,
    80 + (gs % 21),
    80.0 + (gs % 21)
FROM generate_series(1, 500) gs
WHERE gs % 2 = 0 AND ((gs * 17) % 101) = 100;

INSERT INTO certificates (student_id, course_id, certificate_path)
SELECT 
    'S1' || LPAD(gs::text, 3, '0'),
    1,
    'certificates/cert_S1' || LPAD(gs::text, 3, '0') || '_C1.pdf'
FROM generate_series(1, 500) gs
WHERE gs % 2 = 0 AND ((gs * 17) % 101) = 100;


-- 5. Enrollments & Progress for Course 2 (Object Oriented Programming)
-- Assigned to students where gs % 3 = 0
INSERT INTO enrollments (student_id, course_id, status)
SELECT 
    'S1' || LPAD(gs::text, 3, '0'),
    2,
    CASE WHEN ((gs * 13) % 101) = 100 THEN 'COMPLETED' ELSE 'ENROLLED' END
FROM generate_series(1, 500) gs
WHERE gs % 3 = 0;

INSERT INTO progress (student_id, course_id, progress_percentage)
SELECT 
    'S1' || LPAD(gs::text, 3, '0'),
    2,
    ((gs * 13) % 101)::double precision
FROM generate_series(1, 500) gs
WHERE gs % 3 = 0;

INSERT INTO quiz_results (student_id, course_id, score, percentage)
SELECT 
    'S1' || LPAD(gs::text, 3, '0'),
    2,
    75 + (gs % 26),
    75.0 + (gs % 26)
FROM generate_series(1, 500) gs
WHERE gs % 3 = 0 AND ((gs * 13) % 101) = 100;

INSERT INTO certificates (student_id, course_id, certificate_path)
SELECT 
    'S1' || LPAD(gs::text, 3, '0'),
    2,
    'certificates/cert_S1' || LPAD(gs::text, 3, '0') || '_C2.pdf'
FROM generate_series(1, 500) gs
WHERE gs % 3 = 0 AND ((gs * 13) % 101) = 100;


-- 6. Enrollments & Progress for Course 3 (Data Structures)
-- Assigned to students where gs % 5 = 0
INSERT INTO enrollments (student_id, course_id, status)
SELECT 
    'S1' || LPAD(gs::text, 3, '0'),
    3,
    CASE WHEN ((gs * 11) % 101) = 100 THEN 'COMPLETED' ELSE 'ENROLLED' END
FROM generate_series(1, 500) gs
WHERE gs % 5 = 0;

INSERT INTO progress (student_id, course_id, progress_percentage)
SELECT 
    'S1' || LPAD(gs::text, 3, '0'),
    3,
    ((gs * 11) % 101)::double precision
FROM generate_series(1, 500) gs
WHERE gs % 5 = 0;

INSERT INTO quiz_results (student_id, course_id, score, percentage)
SELECT 
    'S1' || LPAD(gs::text, 3, '0'),
    3,
    70 + (gs % 31),
    70.0 + (gs % 31)
FROM generate_series(1, 500) gs
WHERE gs % 5 = 0 AND ((gs * 11) % 101) = 100;

INSERT INTO certificates (student_id, course_id, certificate_path)
SELECT 
    'S1' || LPAD(gs::text, 3, '0'),
    3,
    'certificates/cert_S1' || LPAD(gs::text, 3, '0') || '_C3.pdf'
FROM generate_series(1, 500) gs
WHERE gs % 5 = 0 AND ((gs * 11) % 101) = 100;


-- 7. Enrollments & Progress for Course 6 (Web Development)
-- Assigned to students where gs % 4 = 0
INSERT INTO enrollments (student_id, course_id, status)
SELECT 
    'S1' || LPAD(gs::text, 3, '0'),
    6,
    CASE WHEN ((gs * 19) % 101) = 100 THEN 'COMPLETED' ELSE 'ENROLLED' END
FROM generate_series(1, 500) gs
WHERE gs % 4 = 0;

INSERT INTO progress (student_id, course_id, progress_percentage)
SELECT 
    'S1' || LPAD(gs::text, 3, '0'),
    6,
    ((gs * 19) % 101)::double precision
FROM generate_series(1, 500) gs
WHERE gs % 4 = 0;

INSERT INTO quiz_results (student_id, course_id, score, percentage)
SELECT 
    'S1' || LPAD(gs::text, 3, '0'),
    6,
    80 + (gs % 21),
    80.0 + (gs % 21)
FROM generate_series(1, 500) gs
WHERE gs % 4 = 0 AND ((gs * 19) % 101) = 100;

INSERT INTO certificates (student_id, course_id, certificate_path)
SELECT 
    'S1' || LPAD(gs::text, 3, '0'),
    6,
    'certificates/cert_S1' || LPAD(gs::text, 3, '0') || '_C6.pdf'
FROM generate_series(1, 500) gs
WHERE gs % 4 = 0 AND ((gs * 19) % 101) = 100;


-- 8. Enrollments & Progress for Course 7 (Database Systems)
-- Assigned to students where gs % 6 = 0
INSERT INTO enrollments (student_id, course_id, status)
SELECT 
    'S1' || LPAD(gs::text, 3, '0'),
    7,
    CASE WHEN ((gs * 23) % 101) = 100 THEN 'COMPLETED' ELSE 'ENROLLED' END
FROM generate_series(1, 500) gs
WHERE gs % 6 = 0;

INSERT INTO progress (student_id, course_id, progress_percentage)
SELECT 
    'S1' || LPAD(gs::text, 3, '0'),
    7,
    ((gs * 23) % 101)::double precision
FROM generate_series(1, 500) gs
WHERE gs % 6 = 0;

INSERT INTO quiz_results (student_id, course_id, score, percentage)
SELECT 
    'S1' || LPAD(gs::text, 3, '0'),
    7,
    78 + (gs % 23),
    78.0 + (gs % 23)
FROM generate_series(1, 500) gs
WHERE gs % 6 = 0 AND ((gs * 23) % 101) = 100;

INSERT INTO certificates (student_id, course_id, certificate_path)
SELECT 
    'S1' || LPAD(gs::text, 3, '0'),
    7,
    'certificates/cert_S1' || LPAD(gs::text, 3, '0') || '_C7.pdf'
FROM generate_series(1, 500) gs
WHERE gs % 6 = 0 AND ((gs * 23) % 101) = 100;

COMMIT;
