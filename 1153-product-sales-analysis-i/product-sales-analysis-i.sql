# Write your MySQL query statement below
select product_name,year,price from sales s join product p on s.product_id=p.product_id ; 
#we can use this inner join becoz of product_id i s a fk for sales  table


#select p.product_name,s.year,s.price from sales s left join product p on s.product_id=p.product_id;
#here fk has exact match so we can use join itself
