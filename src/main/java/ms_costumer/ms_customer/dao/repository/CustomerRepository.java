package ms_costumer.ms_customer.dao.repository;

import ms_costumer.ms_customer.dao.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerRepository extends JpaRepository<Customer,Long> {
}
