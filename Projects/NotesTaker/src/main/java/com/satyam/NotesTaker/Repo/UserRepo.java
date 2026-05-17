package com.satyam.NotesTaker.Repo;

import com.satyam.NotesTaker.Model.Users;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepo  extends JpaRepository<Users,Long> {
    Users findByUsername(String username);
}
