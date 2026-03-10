package org.example.model;

import jakarta.persistence.*;

@Entity

public class AnOrder {

    @Id

    int orderId;
    int totalAmount;

    @ManyToOne
    Customer custId;

    @ManyToOne
    Item itemId;

    public int getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(int totalAmount) {
        this.totalAmount = totalAmount;
    }
}
