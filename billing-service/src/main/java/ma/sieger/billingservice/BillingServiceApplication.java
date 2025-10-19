package ma.sieger.billingservice;

import ma.sieger.billingservice.entities.Bill;
import ma.sieger.billingservice.entities.ProductItem;
import ma.sieger.billingservice.feign.CustomerRestClient;
import ma.sieger.billingservice.feign.ProductRestClient;
import ma.sieger.billingservice.model.Customer;
import ma.sieger.billingservice.model.Product;
import ma.sieger.billingservice.repository.BillRespository;
import ma.sieger.billingservice.repository.ProductItemRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Bean;

import java.util.Collection;
import java.util.Date;
import java.util.Random;

@SpringBootApplication
@EnableFeignClients
public class BillingServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(BillingServiceApplication.class, args);
    }

    @Bean
    CommandLineRunner commandLineRunner(BillRespository billRespository,
                                        ProductItemRepository productItemRepository,
                                        CustomerRestClient  customerRestClient,
                                        ProductRestClient  productRestClient) {
        return args -> {
            Collection<Customer> customers = customerRestClient.getAllCustomers().getContent();
            Collection<Product> products = productRestClient.getAllProducts().getContent();

            customers.forEach(customer -> {
                Bill bill = Bill.builder()
                        .billingDate(new Date())
                        .customerId(customer.getId())
                        .build();
                billRespository.save(bill);

                products.forEach(product -> {
                    ProductItem productItem = ProductItem.builder()
                            .bill(bill)
                            .productId(product.getId())
                            .quantity(1 + new Random().nextInt(15))
                            .unitPrice(product.getPrice())
                            .build();
                    productItemRepository.save(productItem);
                });
            });
        };
    }
}
