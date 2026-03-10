package com.dk.dao;

import com.dk.models.ActorModel;

import java.sql.*;

public class ActorDao {

    //CRUD Operations

    public void printAllActors() throws SQLException {
        Connection connection;
        try {
            connection = DBConnection.getConnection();
            Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery("select * from actor");

            while (resultSet.next()) {
                int empid = resultSet.getInt(1);
                String firstName = resultSet.getString(2);
                String lastName = resultSet.getString(3);

                System.out.println(empid + "\t" + firstName + " " + lastName);
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public void printActorById(int id) throws SQLException {
        Connection connection;
        try {
            connection = DBConnection.getConnection();
            Statement statement = connection.createStatement();

            ResultSet resultSet = statement.executeQuery("select * from actor where actor_id = " + id);

            if (resultSet.next()) {
                int actorid = resultSet.getInt(1);
                String firstName = resultSet.getString(2);
                String lastName = resultSet.getString(3);

                System.out.println(actorid + "\t" + firstName + " " + lastName);
            }
            else {
                System.out.println("No actor available by this id");
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public void addActor(ActorModel emp) throws SQLException {
        Connection connection;
        try {
            connection = DBConnection.getConnection();

            PreparedStatement stmt = connection.prepareStatement("insert into actor values (?,?,?,?)");
            stmt.setInt(1, emp.getActorId());
            stmt.setString(2, emp.getFirstName());
            stmt.setString(3, emp.getLastName());
            stmt.setString(4, emp.getUpdatedDate());

            int rowsUpdated = stmt.executeUpdate();
            if (rowsUpdated != 1) {
                throw new RuntimeException("Some error occured");
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public void deleteActor(int actorId) throws SQLException {
        Connection connection;

        try {
            connection = DBConnection.getConnection();

            PreparedStatement statement = connection.prepareStatement("delete from actor where actor_id = " + actorId);

            int rowsUpdated = statement.executeUpdate();
            if (rowsUpdated != 1) {
                throw new RuntimeException("Unable to delete it");
            }

        } catch (Exception e) {
            System.out.println("Cannot do this");
        }
    }

    public void updateActor(String details, int actorId) throws SQLException {
        Connection connection;
        try {
            connection = DBConnection.getConnection();

            PreparedStatement update = connection.prepareStatement("update actor set first_name = ? where actor_id = ?");

            update.setString(1, details);
            update.setInt(2, actorId);

            int rowsUpdated = update.executeUpdate();
            if (rowsUpdated != 1) {
                throw new RuntimeException("Some error occured");
            }
        } finally {
            System.out.println("Actor updated");
        }
    }
}
