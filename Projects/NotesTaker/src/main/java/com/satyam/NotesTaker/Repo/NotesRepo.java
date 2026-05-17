package com.satyam.NotesTaker.Repo;

import com.satyam.NotesTaker.Model.Note;
import org.springframework.data.jpa.repository.JpaRepository;

public interface NotesRepo extends JpaRepository<Note,Long> {


    Object findByUsername(String username);
}
