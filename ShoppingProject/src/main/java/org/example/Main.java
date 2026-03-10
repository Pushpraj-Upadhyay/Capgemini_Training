package org.example;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import org.example.model.Customer;
import org.example.model.Item;


public class Main {
    static void main() {

        EntityManagerFactory emf = Persistence.createEntityManagerFactory("shopping-pu");
        EntityManager em = emf.createEntityManager();
        System.out.println(em);

        em.getTransaction().begin();
        Customer customer = new Customer();
        customer.setName("Pushpraj");
        customer.setEmail("abc@email.com");
        customer.setAddress("UP");

        Item item = new Item();
        item.setName("Sneakers");
        item.setPrice(1990);
        item.setProductType("Shoes");

        em.persist(item);
        em.getTransaction().commit();

        em.close();
        emf.close();
    }
}
