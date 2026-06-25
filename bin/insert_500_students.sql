-- SQL Script to generate 500 student records using generate_series

BEGIN;

-- 1. Insert 500 student users
INSERT INTO users (username, password, role)
SELECT
    'student' || gs,
    'pass' || gs,
    'STUDENT'
FROM generate_series(1, 500) gs;

-- 2. Insert 500 student profiles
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

COMMIT;
