package com.oops;

import com.oops.entity.Customer;

public class App {

    static void main() {
        Customer c1 = new Customer();
        Customer c2 = new Customer();

        IO.println(c1.getId());  //prints 0 because no id assigned
        c1.setId(101);
        IO.println(c1.getId());

        c1.setAge(20);
        c1.setName("Yalini");
        IO.println("id : "+ c1.getId()+" Name : "+c1.getName()+" age : " + c1.getAge());
    }
}
