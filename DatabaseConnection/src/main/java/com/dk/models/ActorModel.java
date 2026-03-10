package com.dk.models;

public class ActorModel {

    private int actorId;
    private String firstName;
    private String lastName;
    private String updatedDate;

    // Default Constructor
    public ActorModel() {
    }

    // Parameterized Constructor
    public ActorModel(int actorId, String firstName, String lastName,
                      String updatedDate) {

        this.actorId = actorId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.updatedDate = updatedDate;
    }

    // Getters and Setters

    public int getActorId() {
        return actorId;
    }

    public void setActorId(int setActorId) {
        this.actorId = setActorId;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getUpdatedDate() {
        return updatedDate;
    }

    @Override
    public String toString() {
        return actorId + " " + firstName + " " + lastName +
                " | " + updatedDate;
    }
}