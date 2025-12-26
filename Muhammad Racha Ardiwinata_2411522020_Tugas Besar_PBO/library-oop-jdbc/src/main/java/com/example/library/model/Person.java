package com.example.library.model;

public abstract class Person {
    // Atribut umum untuk turunan Person
    protected int id;
    protected String name;
    protected String phone;

    // Constructor
    public Person(int id, String name, String phone) {
        this.id = id;       // set id
        this.name = name;   // set name
        this.phone = phone; // set phone
    }

    // Getter
    public int getId() { return id; }            // ambil id
    public String getName() { return name; }     // ambil nama
    public String getPhone() { return phone; }   // ambil phone

    // Setter
    public void setName(String name) { this.name = name; }       // ubah nama
    public void setPhone(String phone) { this.phone = phone; }   // ubah phone

    @Override
    public String toString() {
        // Representasi string
        return "id=" + id + ", name='" + name + "', phone='" + phone + "'";
    }
}
