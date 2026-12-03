# Day 15 – Subscription Calculator and Optional

## Objective
Practise Java Optional and Date/Time API through subscription management and safe user lookup.

## Assignment 1 – Subscription Calculator

### Features

| Feature | Implementation |
|---|---|
| Subscription expiry | `LocalDate` + `Period` |
| Days remaining | `ChronoUnit.DAYS.between()` |
| Grace period | `plusDays(7)` |
| Current date and time | `LocalDateTime` |
| IST and UTC conversion | `ZonedDateTime` |
| Date formatting | `DateTimeFormatter` |
| Time difference | `Duration` |

## Assignment 2 – Optional-Based User Lookup

### Features

| Optional Method | Purpose |
|---|---|
| `of()` | Creates Optional with a non-null value |
| `ofNullable()` | Handles nullable values |
| `empty()` | Creates empty Optional |
| `map()` | Transforms a contained value |
| `flatMap()` | Transforms into another Optional without nesting |
| `orElse()` | Provides a default value |
| `orElseGet()` | Generates a default value when empty |
| `orElseThrow()` | Throws an exception when empty |

### Custom Exception

Implemented `UserNotFoundException` to handle missing users.

## Important Notes

- Prefer Optional as a return type when a result may be absent.
- Avoid using Optional as a field or method parameter in ordinary application models.
- `LocalDate` stores a date without time or timezone.
- `LocalDateTime` stores date and time without timezone.
- `ZonedDateTime` stores date, time and timezone.
- `Period` represents date-based amounts such as months and days.
- `Duration` represents time-based amounts such as hours and seconds.

## Execution

Requires Java 17 or later.

```bash
cd day-15/src

javac SubscriptionCalculator.java
java SubscriptionCalculator

javac UserLookupService.java
java UserLookupService
```

## Learning Outcomes

- Calculated subscription expiry and grace periods.
- Practised date and time conversions.
- Understood IST and UTC time zones.
- Replaced null-based lookups with Optional.
- Applied Optional operations and custom exceptions.

## Conclusion

Successfully implemented subscription management and safe user lookup using Java's Date/Time API and Optional.
