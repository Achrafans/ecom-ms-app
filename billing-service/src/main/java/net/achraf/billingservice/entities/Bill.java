package net.achraf.billingservice.entities;

import jakarta.persistence.*;
import lombok.*;
import net.achraf.billingservice.model.Customer;

import java.util.Date;
import java.util.List;

@Entity
@Getter @Setter @AllArgsConstructor @NoArgsConstructor @Builder
public class Bill {
    @Id @GeneratedValue
    private Long id;
    private Date billingDate;
    private long customerId;
    @OneToMany(mappedBy = "bill" )
    private List<ProductItem> productItems;
    @Transient
    public Customer customer;
}
