# Write your MySQL query statement below

select
    query_name,
    ROUND(AVG(RATING/POSITION),2) quality,
    ROUND(AVG(rating<3)*100,2) poor_query_percentage
FROM Queries
WHERE query_name IS NOT NULL
GROUP BY query_name;