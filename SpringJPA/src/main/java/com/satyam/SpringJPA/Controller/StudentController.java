package com.satyam.SpringJPA.Controller;

import com.satyam.SpringJPA.Model.Students;
import com.satyam.SpringJPA.Repo.StudentRepo;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/student")
public class StudentController {
    private final StudentRepo repo;

    public StudentController(StudentRepo repo) {
        System.out.println("StudentControllerCalled");
        this.repo = repo;
    }



    @PostMapping
    public Students addStudent(@RequestBody Students students){

        return repo.save(students);

    }

    @GetMapping
    public List<Students> getStudents() {
        return repo.findAll();


    }

}
