package uz.booker.batches.config;

import org.springframework.batch.item.ItemProcessor;
import uz.booker.batches.entity.Customer;

public class CustomerProcessor implements ItemProcessor<Customer, Customer> {

    @Override
    public Customer process(Customer item) throws Exception {
        // all the business logic goes here
        item.setId(null);
        return item;
    }


}
