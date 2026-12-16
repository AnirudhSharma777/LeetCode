# Write your MySQL query statement below


SELECT MAX(e.salary) AS SecondHighestSalary FROM Employee e
WHERE e.salary < (SELECT MAX(e1.salary) FROM Employee e1)