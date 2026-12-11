# Write your MySQL query statement below

-- SELECT
-- d.name AS Department,
-- e.name AS Employee,
-- e.salary AS Salary
-- FROM Employee e
-- JOIN Department d ON e.departmentId = d.id
-- WHERE e.salary = (
--     SELECT MAX(e2.salary) FROM Employee e2
--     WHERE e2.departmentId = e.departmentId
-- );



# Solving using group by

# find the max salary in each departmentId
-- SELECT departmentId,
-- MAX(salary) as MaxSalary
-- FROM Empolyee
-- GROUP BY departmentId

SELECT 
    d.name AS Department,
    e.name AS Employee,
    e.salary AS Salary
FROM Employee e
JOIN Department d 
    ON e.departmentId = d.id
JOIN (
    SELECT departmentId,
    MAX(salary) as MaxSalary
    FROM Employee
    GROUP BY departmentId
) m
ON e.departmentId = m.departmentId AND e.salary = m.MaxSalary