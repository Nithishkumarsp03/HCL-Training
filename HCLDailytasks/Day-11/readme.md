
# AI-Generated Java Code Review

## 1. Prompt Comparison

### Vague Prompt
Create a Student class in Java.

### Specific Prompt
Create an encapsulated Java Student POJO with private fields,
constructor validation, defensive copying, getters, setters,
equals(), hashCode(), and toString().

## 2. Issues Identified and Fixed

| No. | Issue | Solution |
|---|---|---|
| 1 | Public fields | Used private fields |
| 2 | Internal list exposed | Used unmodifiable list |
| 3 | Missing null validation | Used Objects.requireNonNull |
| 4 | Duplicate student IDs | Used HashMap and duplicate check |
| 5 | Linear search | Used HashMap lookup |
| 6 | Missing equals/hashCode | Implemented both methods |
| 7 | Swallowed exceptions | Used meaningful exceptions |

## 3. Testing

- Student creation
- Add student
- Search student
- Update student
- Delete student
- Duplicate ID validation
- Null validation

## 4. Conclusion

AI-generated code can save development time.
However, generated code must be reviewed for encapsulation,
validation, collection selection, exception handling,
and object equality before production use.
