package com.satyam.SpringJPA.Repo;

import com.satyam.SpringJPA.Model.Students;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepo  extends JpaRepository<Students,Integer> {

    public void hello();


}
