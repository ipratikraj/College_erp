# College ERP — Java Full Stack

College Management System built with **Spring Boot + Thymeleaf + H2 Database**.

## Login Credentials

| Role    | Username  | Password    |
|---------|-----------|-------------|
| Admin   | admin     | admin123    |
| Teacher | teacher1  | teacher123  |
| Student | student1  | student123  |

## How to Run

**Requirements:** Java 17+, Maven

```bash
mvn spring-boot:run
```

Open: http://localhost:8080

## Project Structure

```
college-erp/
├── pom.xml                         ← Dependencies (like requirements.txt)
├── README.md
├── .gitignore
└── src/main/
    ├── java/app/
    │   ├── Main.java                   ← App entry point
    │   ├── config/
    │   │   └── SecurityConfig.java     ← Login rules
    │   ├── models/                     ← Database tables
    │   │   ├── Role.java
    │   │   ├── User.java
    │   │   ├── Department.java
    │   │   ├── Course.java
    │   │   ├── CollegeClass.java
    │   │   ├── Student.java
    │   │   ├── Teacher.java
    │   │   ├── Assignment.java
    │   │   ├── AttendanceSession.java
    │   │   ├── Attendance.java
    │   │   └── Marks.java
    │   ├── repositories/               ← Database queries
    │   │   ├── UserRepo.java
    │   │   ├── DepartmentRepo.java
    │   │   ├── CourseRepo.java
    │   │   ├── CollegeClassRepo.java
    │   │   ├── StudentRepo.java
    │   │   ├── TeacherRepo.java
    │   │   ├── AssignmentRepo.java
    │   │   ├── AttendanceSessionRepo.java
    │   │   ├── AttendanceRepo.java
    │   │   └── MarksRepo.java
    │   ├── services/                   ← Business logic
    │   │   ├── LoginService.java
    │   │   ├── SampleDataLoader.java
    │   │   ├── AttendanceService.java
    │   │   └── MarksService.java
    │   └── controllers/                ← URL handlers
    │       ├── AuthController.java
    │       ├── StudentController.java
    │       ├── TeacherController.java
    │       └── AdminController.java
    └── resources/
        ├── application.properties      ← Config
        └── templates/                  ← HTML pages
            ├── layout.html
            ├── login.html
            ├── student/
            │   ├── dashboard.html
            │   ├── attendance.html
            │   ├── attendance-detail.html
            │   └── marks.html
            ├── teacher/
            │   ├── dashboard.html
            │   ├── attendance-sessions.html
            │   ├── take-attendance.html
            │   └── marks.html
            └── admin/
                ├── dashboard.html
                ├── add-student.html
                ├── add-teacher.html
                └── assign.html
```
