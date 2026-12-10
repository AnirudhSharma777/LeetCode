# Write your MySQL query statement below

SELECT firstName, lastName,city,state from Address AS T
RIGHT JOIN Person AS P ON T.personId = P.personId