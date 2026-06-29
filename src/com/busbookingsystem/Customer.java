package com.busbookingsystem;

public class Customer {
    private int customerId;
    private String name;
    private String password;
    private int age;
    private String gender;

    public Customer(int customerId, String name, String password, int age, String gender) {
        this.customerId = customerId;
        this.name = name;
        this.password = password;
        this.age = age;
        this.gender = gender;
    }

    public int getCustomerId() {
        return customerId;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getPassword() {
        return password;
    }

    public String getGender() {
        return gender;
    }

    @Override
    public String toString() {
        return "Customer{" +
                "customerId=" + customerId +
                ", name='" + name + '\'' +
                ", password='" + password + '\'' +
                ", age=" + age +
                ", gender='" + gender + '\'' +
                '}';
    }
}

