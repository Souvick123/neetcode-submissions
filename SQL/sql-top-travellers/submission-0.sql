WITH rides_cte as (select user_id, sum(distance) as travelled_distance from rides group by user_id)

select * from (select name, COALESCE(travelled_distance, 0) AS travelled_distance from users u
left JOIN rides_cte r on r.user_id = u.id)
order by travelled_distance desc, name asc