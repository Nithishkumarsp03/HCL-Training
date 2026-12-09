# Merge Conflict Resolution

## Objective
To understand how Git handles conflicting changes made in different branches.

## Branches Created

- `feature/update-student-name`
- `feature/update-student-name-2`

## Conflict Scenario

Both branches modified the same student name line in `Student.java`.

Branch 1:
```java
private String name = "Arun";
```

Branch 2:
```java
private String name = "Arun Kumar";
```

## Conflict Resolution

1. Merged the first branch into the second branch.
2. Git detected conflicting changes in `Student.java`.
3. Opened the file and inspected the conflict markers.
4. Selected the final student name.
5. Removed Git conflict markers.
6. Executed `git add` to stage the resolved file.
7. Committed the resolution.

## Commands Used

```bash
git merge feature/update-student-name
git status
git add assignment-3
git commit -m "resolve student name merge conflict"
```

## Result

The merge conflict was successfully resolved, and the final version was committed to Git.