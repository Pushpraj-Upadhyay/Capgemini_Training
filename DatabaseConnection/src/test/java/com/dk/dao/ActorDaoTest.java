package com.dk.dao;

import com.dk.models.ActorModel;
import org.junit.jupiter.api.Test;

import java.sql.SQLException;

public class ActorDaoTest {

    @Test
    public void getAllActors() {
        ActorDao edao = new ActorDao();
        try {
            edao.printAllActors();
        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("Unable to get actors");
        }
    }

    @Test
    public void getActorById() {
        ActorDao edao = new ActorDao();
        try {
            int actorId = 202;
            edao.printActorById(actorId);
        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("Unable to get any actor");
        }
    }

    @Test
    public void addActor() {
        ActorDao edao = new ActorDao();
        try {
            int actorId = 202;
            String firstName = "Pushpraj";
            String secondName = "Upadhyay";
            String updatedDate = "2026-02-27 14:27:30";
            ActorModel emp = new ActorModel(actorId, firstName, secondName, updatedDate);
            edao.addActor(emp);
        } catch (Exception e) {
            System.out.println("Cannot add Actor!!");
        }
    }

    @Test
    public void deleteActor() {
        ActorDao edao = new ActorDao();
        try {
            int actorId = 201;
            edao.deleteActor(actorId);

        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {

        }
    }

    @Test
    public void updateActor() {
        ActorDao edao = new ActorDao();
        try {
            int actorId = 202;
            String firstName = "Pushpa";
            edao.updateActor(firstName, actorId);
        } catch (Exception e) {
            System.out.println("Cannot add Actor!!");
        }
    }
}
