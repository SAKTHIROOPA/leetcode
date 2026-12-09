# Write your MySQL query statement below
select  e2.name
#here e2 is a manager name ,we need n\manager name as a output
# not the employee e1.name
from employee e1 join employee e2
on e1.managerid=e2.id
group by e1.managerid
having count(*)>=5;