package azz.customer3.repository;

import azz.customer3.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository
public interface CustomerRepository extends JpaRepository<Customer, Integer> {
    @Query("""
            SELECT DISTINCT c
            FROM Customer c
            INNER JOIN c.accounts a
            WHERE a.balance > :balance
            """)
    List<Customer> findCustomersByBalanceGreaterThan(Double balance);
}
