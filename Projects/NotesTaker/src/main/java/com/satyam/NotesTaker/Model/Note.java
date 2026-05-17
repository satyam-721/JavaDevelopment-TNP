package com.satyam.NotesTaker.Model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
public class Note {

    @Id
    @GeneratedValue
    private Long id;
    private String title;
    private String content;
    private String username;

}
