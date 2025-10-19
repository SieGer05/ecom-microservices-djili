package ma.sieger.billingservice.service;

import ma.sieger.billingservice.entities.Bill;
import ma.sieger.billingservice.feign.CustomerRestClient;
import ma.sieger.billingservice.feign.ProductRestClient;
import ma.sieger.billingservice.repository.BillRespository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class BillService {
    private final BillRespository billRespository;
    private final CustomerRestClient customerRestClient;
    private final ProductRestClient productRestClient;

    public BillService(BillRespository billRespository,
                       CustomerRestClient customerRestClient,
                       ProductRestClient productRestClient) {
        this.billRespository = billRespository;
        this.customerRestClient = customerRestClient;
        this.productRestClient = productRestClient;
    }

    public Bill getBill(Long id) {
        Bill bill = billRespository.findById(id)
                .orElseThrow(() -> new RuntimeException("Bill not found"));

        bill.setCustomer(customerRestClient.getCustomerById(bill.getCustomerId()));

        bill.getProductItems().forEach(productItem -> {
            productItem.setProduct(productRestClient.getProductById(productItem.getProductId()));
        });

        return bill;
    }
}