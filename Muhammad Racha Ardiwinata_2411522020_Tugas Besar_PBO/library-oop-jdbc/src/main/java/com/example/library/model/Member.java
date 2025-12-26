package com.example.library.model;

import java.time.LocalDate;

public class Member extends Person {
    // Atribut khusus Member
    private LocalDate joinDate;

    // Constructor
    public Member(int id, String name, String phone, LocalDate joinDate) {
        super(id, name, phone);   // panggil constructor parent (inheritance)
        this.joinDate = joinDate; // set joinDate
    }

    public LocalDate getJoinDate() { return joinDate; }                     // ambil joinDate
    public void setJoinDate(LocalDate joinDate) { this.joinDate = joinDate; } // ubah joinDate

    @Override
    public String toString() {
        // Tambahkan joinDate ke output
        return "Member{" + super.toString() + ", joinDate=" + joinDate + "}";
    }
}
