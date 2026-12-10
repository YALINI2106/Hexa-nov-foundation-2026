package com.oops.entity;

public class Customer {
    private  long id;
    private  String name;
    private int age;
    private static double discount;

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public static double getDiscount() {
        return discount;
    }

    public static void setDiscount(double discount) {
        Customer.discount = discount;
    }
}
