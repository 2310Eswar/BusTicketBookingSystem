package com.busticketbooking;

// Customer class stores the details of a registered user.
// All fields are private - this is called ENCAPSULATION in OOP.
// We use getter methods to read the values from outside this class.

public class Customer {

    // --- FIELDS (private variables that store data) ---
    private int customerId;       // unique ID auto-assigned during sign up
    private String name;          // full name of the customer
    private String password;      // login password (plain text for simplicity)
    private int age;              // age of the customer
    private String gender;        // Male / Female / Other

    // --- CONSTRUCTOR ---
    // A constructor runs when we create a new Customer object.
    // Example: new Customer(1, "Alice", "pass123", 22, "Female")
    public Customer(int customerId, String name, String password, int age, String gender) {
        this.customerId = customerId;   // 'this' refers to the current object's field
        this.name = name;
        this.password = password;
        this.age = age;
        this.gender = gender;
    }

    // --- GETTER METHODS ---
    // These allow other classes to READ the private fields (but not change them)

    public int getCustomerId() {
        return customerId;
    }

    public String getName() {
        return name;
    }

    public String getPassword() {
        return password;
    }

    public int getAge() {
        return age;
    }

    public String getGender() {
        return gender;
    }

    // toString() is called automatically when you print a Customer object.
    @Override
    public String toString() {
        return "Customer ID : " + customerId
                + " | Name     : " + name
                + " | Age      : " + age
                + " | Gender   : " + gender;
    }
}
