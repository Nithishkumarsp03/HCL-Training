# Day 23 – AI-Assisted Java Streams & SQL Validation

## Objective

Practice generating Java Stream pipelines and SQL reports with GitHub Copilot, then validate AI-generated code using manually calculated expected results.

## Requirements

- Java 17+
- MySQL 8+
- IntelliJ IDEA or VS Code
- GitHub Copilot

## Java Stream Lab

Run `java/StreamPipelineLab.java`.

Three pipelines are implemented:

1. Filter completed sales with revenue of at least 100.
2. Group completed sales by category and calculate revenue.
3. Partition completed and non-completed sales and calculate revenue.

Each pipeline is validated using manually calculated expected results and assertions.

## SQL Lab

Open `sql/stream_sql_validation.sql` in MySQL Workbench and execute the script.

Three reports are implemented:

1. Completed order revenue by customer.
2. Completed product sales and revenue.
3. Category revenue greater than 200.

The final query validates the expected row counts:

| Report | Expected rows |
|---|---:|
| Customer revenue | 2 |
| Product sales | 4 |
| Category revenue | 2 |

## Copilot Prompts

### Java

1. Generate a Stream pipeline to filter completed sales with revenue greater than or equal to 100.
2. Generate a `groupingBy` pipeline to calculate completed revenue by category.
3. Generate a `partitioningBy` pipeline to calculate revenue for completed and non-completed sales.

### SQL

1. Generate a query to calculate completed order revenue by customer.
2. Generate a query to calculate completed product sales and revenue.
3. Generate a query to calculate category revenue greater than 200.

Compare Copilot's output with the provided implementations and expected results.

## Common AI-Generated Errors to Check

| Error | Correction |
|---|---|
| Stream pipeline modifies external variables | Prefer stateless operations and collectors |
| Wrong collector used | Verify `groupingBy`, `partitioningBy`, and aggregation logic |
| Unnecessary side effects in `map()` | Use `map()` for transformation |
| Wrong JOIN type | Choose JOIN based on the required rows |
| Missing GROUP BY columns | Include all non-aggregated selected columns |
| Aggregate condition placed in WHERE | Use HAVING for aggregate filters |
| Duplicate rows caused by joins | Check join relationships and aggregation |

## Validation Log

Record the results of your Copilot experiments:

| Test | AI-generated result | Error identified | Correction |
|---|---|---|---|
| Java Pipeline 1 | | | |
| Java Pipeline 2 | | | |
| Java Pipeline 3 | | | |
| SQL Report 1 | | | |
| SQL Report 2 | | | |
| SQL Report 3 | | | |

## Execution

Run the Java file and confirm all assertions pass.

Execute the SQL script in MySQL Workbench and compare the report results and row counts with the expected values.

**Important:** The provided implementations are reference solutions. Generate your own versions with Copilot and document any differences or errors you discover.