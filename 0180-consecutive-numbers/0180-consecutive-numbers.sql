# Write your MySQL query statement below
SELECT DISTINCT l.num AS ConsecutiveNums FROM Logs l
JOIN Logs l1 ON l.id = l1.id-1
JOIN Logs l2 ON l1.id = l2.id-1
WHERE l.num = l2.num AND l1.num = l2.num