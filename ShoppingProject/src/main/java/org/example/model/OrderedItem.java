package org.example.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;

@Entity
public class OrderedItem {

    @Id

    @OneToOne
    AnOrder orderId;

    @OneToOne
    Payment paymentid;
}
