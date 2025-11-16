select orders.product_name as product_name
from orders
	inner join customers
	on orders.customer_id = customers.id
where
	customers.name ilike :customer_name
