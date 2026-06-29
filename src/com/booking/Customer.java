package com.booking;

public class Customer {
    private int custid;
    private String name;
    private String password;
    private int age;
    private String gender;

    public Customer(int custid, String name, String password, int age, String gender) {
        this.custid = custid;
        this.name = name;
        this.password = password;
        this.age = age;
        this.gender = gender;
    }

    public int getCustid() {
        return custid;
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

}
