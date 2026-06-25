# 🎓 SkillBridge LMS & Career Platform - Done By 2500030321-K.Dhana Sree , 2500032509-Spurthi, 2500040203-Divya

[![Java Version](https://img.shields.io/badge/Java-21-orange.svg?style=flat-square&logo=openjdk)](https://openjdk.org/)
[![Database](https://img.shields.io/badge/PostgreSQL-15%2B-blue.svg?style=flat-square&logo=postgresql)](https://www.postgresql.org/)
[![License](https://img.shields.io/badge/license-MIT-green.svg?style=flat-square)](LICENSE)
[![Platform](https://img.shields.io/badge/Platform-Console%20CLI-lightgrey.svg?style=flat-square)]()

SkillBridge is an advanced, console-based **Learning Management System (LMS) and Career Platform** designed to demonstrate the integration of custom **Data Structures & Algorithms (DSA)** with persistent relational database systems (**PostgreSQL**). 

Instead of relying on database aggregations or built-in Java Collection utilities, SkillBridge implements core algorithms (such as **Dijkstra's Algorithm**, **Segment Trees**, **B-Trees**, and **AVL Trees**) from scratch to manage learning path optimization, progress tracking, course listings, and student index structures.

---

## 🏗️ System Architecture & Data Flow

```mermaid
graph TD
    User([User Console CLI]) <--> Main[main.SkillBridgeApp]
    
    subgraph Core Services
        Main <--> Auth[service.AuthenticationService]
        Main <--> CourseMngr[service.CourseManager]
        Main <--> PathPlanner[service.LearningPathPlanner]
        Main <--> RecEngine[service.RecommendationEngineImpl]
        Main <--> Analytics[service.AnalyticsEngine]
        Main <--> RepService[service.ReportService]
    end

    subgraph Custom DSA Structures
        CourseMngr <--> AVL[dsa.AVLTree]
        PathPlanner <--> Graph[dsa.Graph]
        RecEngine <--> Dijkstra[dsa.Dijkstra]
        Analytics <--> SegTree[dsa.SegmentTree]
    end

    subgraph Persistence Layer
        Auth & CourseMngr & RecEngine & Analytics & RepService <--> DAOs[dao.*]
        DAOs <--> Connection[database.DBConnection]
        Connection <--> DB[(PostgreSQL Database)]
    end
```

---

## 🚀 Key Features

* **🔑 In-Memory Student Indexing**: Replaces traditional lookup tables with a custom, in-memory **B-Tree** index for optimized student record retrieval.
* **🌳 Self-Balancing Course Directory**: Employs an **AVL Tree** to sort, structure, and display courses in $O(\log N)$ search/insertion complexity.
* **📈 Range Progress Analytics**: Implements a custom **Segment Tree** built over student progress datasets to quickly aggregate average and maximum progress rates in logarithmic time.
* **🗺️ Dijkstra-Based Learning Paths**: Models courses as node vertices and prerequisite links as directed edges, applying **Dijkstra's Shortest Path Algorithm** to recommend the most optimal path to advanced courses.
* **📝 Assessment & Grading**: Quiz engines evaluate and grade multiple-choice questions instantly, saving historical scores to the database.
* **📊 Automatic Text Reporting**: Generates downloadable documents (`student_report.txt`, `course_report.txt`, `progress_report.txt`, `analytics_report.txt`) under the `/reports` directory.

---

## 📂 Project Hierarchy

```text
Skill_Bridge_Project/
├── bin/                  # Compiled Java class files (.class)
├── sql/                  # Schema definition and database seeding scripts
│   ├── create_tables.sql       # Database schema and basic seeds
│   └── insert_500_students.sql  # Native series generator script (500 students)
├── reports/              # Generated platform analytics reports (TXT outputs)
├── certificates/         # Mock folder for student certificate storage
└── src/
    ├── database/         # PostgreSQL JDBC connection configuration
    ├── dao/              # Data Access Objects executing queries
    ├── models/           # Data Transfer Objects (POJO representations)
    ├── service/          # Business logic engines (analytics, recommendations)
    ├── dsa/              # Custom Data Structures & Algorithms from scratch
    ├── exceptions/       # Custom application exceptions
    ├── interfaces/       # Service contracts and API blueprints
    └── main/             # Main Console CLI runner entries
```

---

## 🛠️ Getting Started & Installation

### Prerequisites
1. Install **Java Development Kit (JDK) 21** or later.
2. Install **PostgreSQL** server and ensure it runs on port `5432`.
3. Obtain the PostgreSQL JDBC Driver jar file (e.g. `postgresql-42.7.11.jar`).

### Database Setup
1. Create a database named `skillbridge` in your PostgreSQL server.
2. Update the connection credentials (`URL`, `USER`, `PASSWORD`) in **[DBConnection.java](src/database/DBConnection.java)** if they differ from the defaults.
3. Reset tables and load schema:
   ```cmd
   # Compile and run the database initializer
   javac -d bin -cp "src;C:/Users/SANGEETHA/Downloads/postgresql-42.7.11.jar" src/database/DBConnection.java src/main/InitDatabase.java
   java -cp "bin;C:/Users/SANGEETHA/Downloads/postgresql-42.7.11.jar" main.InitDatabase
   ```
4. **Seed the 500 Students Dataset**: Run the script **[insert_500_students.sql](sql/insert_500_students.sql)** inside your database tool (e.g., pgAdmin or psql shell) to generate 5 new courses, 500 students, enrollments, progress, and certificates.

---

## 💻 Running the Application

### 1. Compile the Source Code
Compile all package subfolders from the workspace root:
```cmd
javac -d bin -cp "src;C:/Users/SANGEETHA/Downloads/postgresql-42.7.11.jar" src/database/*.java src/models/*.java src/interfaces/*.java src/exceptions/*.java src/dao/*.java src/dsa/*.java src/service/*.java src/utils/*.java src/main/*.java
```

### 2. Launch the Application
Run the Console UI entry point:
```cmd
java -cp "bin;C:/Users/SANGEETHA/Downloads/postgresql-42.7.11.jar" main.SkillBridgeApp
```

---

## 🤝 Contributing
Contributions make the open-source community an amazing place to learn, inspire, and create.
1. Fork the Project.
2. Create your Feature Branch (`git checkout -b feature/AmazingFeature`).
3. Commit your Changes (`git commit -m 'Add some AmazingFeature'`).
4. Push to the Branch (`git push origin feature/AmazingFeature`).
5. Open a Pull Request.

---

## 📄 License
Distributed under the MIT License. See `LICENSE` for more information.
