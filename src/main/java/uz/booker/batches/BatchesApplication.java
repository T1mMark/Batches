package uz.booker.batches;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class BatchesApplication {

    public static void main(String[] args) {
        SpringApplication.run(BatchesApplication.class, args);
    }

}
// Async 38ms 938 записалось
// Async improve 1s 9ms  904 записалось
// with 10 chunk 3s
// with 100 1s