package com.satyam.NotesTaker.Controller;

import com.satyam.NotesTaker.Model.Note;
import com.satyam.NotesTaker.Repo.NotesRepo;
import com.satyam.NotesTaker.TokenUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/note")
public class NotesController {

    @Autowired
    private NotesRepo notesRepo;

    @Autowired
    private TokenUtil tokenUtil;

    @PostMapping
    public Object createNote(@RequestBody Note note,
                             @RequestHeader("Authorization")String token){
        String username = tokenUtil.validateToken(token);

        if(username == null){
            return "Unauthorized";
        }
        note.setUsername(token);

        return notesRepo.save(note);

    }

    @GetMapping
    public Object getNotes(@RequestHeader("Authorization")String token){
        String username = tokenUtil.validateToken(token);
        if(username == null){
            return "Unauthorized";
        }
        return notesRepo.findByUsername(username);
    }

}
