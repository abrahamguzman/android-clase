package com.hiopos.myapplication.kotlin_01;

public class ContactJ {
    int id;
    String email;
    ContactJ contacto = new ContactJ(1, "contacto@gmail");

    public ContactJ(int id, String email) {
        this.id = id;
        this.email = email;
    }
}
