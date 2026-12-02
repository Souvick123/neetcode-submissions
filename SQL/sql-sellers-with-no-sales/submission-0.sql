select seller_name from seller s
LEFT JOIN orders o on (EXTRACT(YEAR FROM o.sale_date)) = 2020 and o.seller_id = s.seller_id
where o.order_id is NULL
order by seller_name