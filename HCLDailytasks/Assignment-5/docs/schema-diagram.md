# Student Course Management – Schema Diagram

## Tables and Relationships

### Student
- student_id – Primary Key
- name
- email
- department
- date_of_birth

### Course
- course_id – Primary Key
- course_name
- instructor
- fee

### Enrollment
- enrollment_id – Primary Key
- student_id – Foreign Key referencing Student
- course_id – Foreign Key referencing Course
- marks
- enrollment_date

## ER Diagram

```mermaid
erDiagram
    STUDENT ||--o{ ENROLLMENT : has
    COURSE ||--o{ ENROLLMENT : contains

    STUDENT {
        INT student_id PK
        VARCHAR name
        VARCHAR email
        VARCHAR department
        DATE date_of_birth
    }

    COURSE {
        INT course_id PK
        VARCHAR course_name
        VARCHAR instructor
        DECIMAL fee
    }

    ENROLLMENT {
        INT enrollment_id PK
        INT student_id FK
        INT course_id FK
        DECIMAL marks
        DATE enrollment_date
    }
```

## Relationship Explanation

- One student can have multiple enrollments.
- One course can have multiple enrollments.
- Enrollment connects Student and Course through foreign keys.
- The combination of student_id and course_id is unique in Enrollment.