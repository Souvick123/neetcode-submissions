select customer_id, customer_name  from customers where customer_id in (select customer_id from orders group by customer_id having 
count(CASE WHEN product_name = 'A' THEN 1 END) > 0
AND count(CASE WHEN product_name = 'B' THEN 1 END) > 0
AND count(CASE WHEN product_name = 'C' THEN 1 END) = 0
) ORDER By customer_name