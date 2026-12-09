erDiagram
STUDENTS ||--o{ ENROLLMENTS : registers
COURSES ||--o{ ENROLLMENTS : contains
FACULTY ||--o{ COURSES : teaches

    STUDENTS {
        int student_id PK
        varchar student_name
        varchar email UK
    }

    FACULTY {
        int faculty_id PK
        varchar faculty_name
    }

    COURSES {
        int course_id PK
        varchar course_name
        int faculty_id FK
        decimal fee
    }

    ENROLLMENTS {
        int registration_id PK
        int student_id FK
        int course_id FK
        date registered_on
    }