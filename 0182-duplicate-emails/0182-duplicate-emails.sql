# Write your MySQL query statement below

# using Group by + having
-- SELECT p.email AS Email FROM Person p
-- GROUP BY p.email
-- HAVING COUNT(*) > 1

# Self Join

SELECT DISTINCT p.email AS Email FROM Person p
Join Person p1 on p.email = p1.email AND p.id <> p1.id