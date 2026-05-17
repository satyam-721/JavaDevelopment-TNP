package com.satyam.OneToOne;

import jakarta.persistence.*;
import jakarta.persistence.OneToOne;

@Entity
public class Student {

    Student(){
        System.out.println("Student Constructor Called");
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String name;

    @JoinColumn(name = "id_card_id")   // name represent forien key column in This table
    @OneToOne
    private Id_Card idCard;


    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Id_Card getIdCard() {
        return idCard;
    }

    public void setIdCard(Id_Card idCard) {
        this.idCard = idCard;
    }
}
