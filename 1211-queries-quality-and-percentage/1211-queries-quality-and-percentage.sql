# Write your MySQL query statement below

SELECT 
    query_name,
    ROUND(AVG(RATING/POSITION),2)quality,
    ROUND(AVG(RATING<3)*100,2)poor_query_percentage
FROM QUERIES
WHERE query_name is not null
GROUP BY query_name;