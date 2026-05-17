package com.satyam.NotesTaker.Controller;


import com.satyam.NotesTaker.Model.Users;
import com.satyam.NotesTaker.Repo.NotesRepo;
import com.satyam.NotesTaker.Repo.UserRepo;
import com.satyam.NotesTaker.TokenUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")

public class AuthController {

    @Autowired
    private UserRepo userRepo;

    @Autowired
    private NotesRepo  notesRepo;

    @Autowired
    private TokenUtil tokenUtil;

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody Users user){
        System.out.println("Registered");
        System.out.println(user.getId());
        System.out.println(user.getUsername());
        System.out.println(user.getPassword());
        userRepo.save(user);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body("Registered");

    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Users user){
        Users dbUser = userRepo.findByUsername(user.getUsername());
        if(dbUser == null){
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("User_not_found");
        }
        else if( ! dbUser.getPassword().equals(user.getPassword())){
             return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body("Unauthorise");
        }

        String token = tokenUtil.generateToken(
                dbUser.getUsername(),
                dbUser.getRole()
        );

        return ResponseEntity.ok(token);

    }
}
