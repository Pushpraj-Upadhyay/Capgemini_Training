package org.example;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import org.example.org.example.model.Trainer;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("trainingcapg_pu");
        EntityManager em = emf.createEntityManager();
        System.out.println(em);

        em.getTransaction().begin();
        Trainer tr1 = new Trainer(); // creating new trainer
        tr1.setName("Pushpraj");    // inserting values into trainer object
        tr1.setSpecialization("Java");

        em.persist(tr1);
        em.getTransaction().commit();

        Trainer fetchTrainer = em.find(Trainer.class, 1); // fetching data from database with id = 1
        System.out.println(fetchTrainer);
        em.close();
        emf.close();

    }
}
