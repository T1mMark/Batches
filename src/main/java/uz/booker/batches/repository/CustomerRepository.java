package uz.booker.batches.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import uz.booker.batches.entity.Customer;

@Repository
public interface CustomerRepository extends JpaRepository<Customer, Long> {
}
