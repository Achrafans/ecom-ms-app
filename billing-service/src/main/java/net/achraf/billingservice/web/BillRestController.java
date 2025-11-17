package net.achraf.billingservice.web;

import net.achraf.billingservice.entities.Bill;
import net.achraf.billingservice.feign.CustomerServiceRestClient;
import net.achraf.billingservice.feign.InventoryServiceRestClient;
import net.achraf.billingservice.model.Customer;
import net.achraf.billingservice.model.Product;
import net.achraf.billingservice.repository.BillRepository;
import net.achraf.billingservice.repository.ProductItemRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class BillRestController {
    private BillRepository billRepository;
    private ProductItemRepository productItemRepository;
    private CustomerServiceRestClient customerServiceRestClient;
    private InventoryServiceRestClient inventoryServiceRestClient;

    public BillRestController(BillRepository billRepository,ProductItemRepository productItemRepository, CustomerServiceRestClient customerServiceRestClient, InventoryServiceRestClient inventoryServiceRestClient ) {
        this.billRepository = billRepository;
        this.productItemRepository = productItemRepository;
        this.customerServiceRestClient = customerServiceRestClient;
        this.inventoryServiceRestClient = inventoryServiceRestClient;

    }

    @GetMapping("/bills/{id}")
    public Bill getBillById(@PathVariable long id) {
        Bill bill = billRepository.findById(id).orElse(null);
        Customer customer = customerServiceRestClient.findCustomerById(id);
        bill.setCustomer(customer);
        bill.getProductItems().forEach(productItem -> {
            Product product = inventoryServiceRestClient.getProduct(productItem.getProductId());
            productItem.setProduct(product);
        });

        return bill;
    }
}
