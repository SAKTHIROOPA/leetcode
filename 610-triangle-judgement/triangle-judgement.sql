# Write your MySQL query statement below
#x+y>z and y+z>x and x+z>y --> triangle formation rule

select 
 x,y,z,
 if((x + y > z and y + z > x and x + z > y),'Yes' ,'No')as triangle
from triangle