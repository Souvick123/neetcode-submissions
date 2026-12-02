select s.name from 
sales_person s
LEFT JOIN orders o ON o.sales_id = s.sales_id
LEFT JOIN company c ON c.com_id = o.com_id
group by s.sales_id, s.name 
having count(CASE WHEN c.name = 'CRIMSON' THEN 1 END) = 0