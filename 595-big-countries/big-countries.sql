# Write your MySQL query statement below
##select name,population,area from world where area>=3000000 or population>=25000000;
select name,area,population from world w where w.area>=3000000 or w.population>=25000000;