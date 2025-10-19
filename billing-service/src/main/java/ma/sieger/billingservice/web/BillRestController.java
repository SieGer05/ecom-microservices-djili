package ma.sieger.billingservice.web;

import ma.sieger.billingservice.entities.Bill;
import ma.sieger.billingservice.service.BillService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class BillRestController {
    private final BillService billService;

    public BillRestController(BillService billService) {
        this.billService = billService;
    }

    @GetMapping(path = "/bills/{id}")
    public Bill getBill(@PathVariable Long id){
        return billService.getBill(id);
    }
}