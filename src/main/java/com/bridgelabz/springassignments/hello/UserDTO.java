package com.bridgelabz.springassignments.hello;

// Spring converts incoming JSON into this simple Java object.
public class UserDTO {
    private String firstName;
    private String lastName;

    public UserDTO() {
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
}
