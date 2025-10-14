package ma.sieger.customerservice;

import ma.sieger.customerservice.entities.Customer;
import ma.sieger.customerservice.repository.CustomerRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class CustomerServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(CustomerServiceApplication.class, args);
    }

    @Bean
    CommandLineRunner init(CustomerRepository repository) {
        return args -> {
            repository.save(Customer.builder()
                    .name("Mohamed")
                    .email("med@gmail.com")
                    .build());
            repository.save(Customer.builder()
                    .name("Amine")
                    .email("amine@gmail.com")
                    .build());
            repository.save(Customer.builder()
                    .name("Said")
                    .email("said@gmail.com")
                    .build());
            repository.findAll().forEach(customer -> {
                System.out.println("+--------------------------------+");
                System.out.println(customer.getId());
                System.out.println(customer.getName());
                System.out.println(customer.getEmail());
            });
        };
    }
}