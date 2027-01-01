# Write your MySQL query statement below

SELECT DISTINCT player_id ,MIN(event_date) AS first_login
FROM ACTIVITY
GROUP BY player_id;
