# Write your MySQL query statement below
#select t1.id from weather t1 join weather t2
# on datediff(t1.recorddate,t2.recorddate)=1 where  t1.temperature>t2.temperature;

select w1.id
from weather w1 join weather w2
on datediff(w1.recorddate,w2.recorddate)=1
where w1.temperature>w2.temperature;