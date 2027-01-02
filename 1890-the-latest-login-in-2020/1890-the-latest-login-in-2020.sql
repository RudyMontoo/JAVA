# Write your MySQL query statement below
select user_id, MAX(time_stamp) as last_stamp  from (select * from Logins where year(time_stamp)=2020) as t group by user_id;