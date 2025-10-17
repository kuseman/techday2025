package se.kuseman.techday.controller;

public class Customer {
    private String customerNumber;
    private String name;
    private String email;
    private String address;

    public Customer(String customerNumber, String name, String email, String address) {
        this.customerNumber = customerNumber;
        this.name = name;
        this.email = email;
        this.address = address;
    }

    public String getCustomerNumber() {
        return customerNumber;
    }

    public void setCustomerNumber(String customerNumber) {
        this.customerNumber = customerNumber;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }
}
