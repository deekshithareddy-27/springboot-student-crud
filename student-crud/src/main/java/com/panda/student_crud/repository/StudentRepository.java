// This layer is responsible for interacting with database
//Spring Data JPA provides built-in CRUD methods so we don't need to write SQL manually
package com.panda.student_crud.repository;
import com.panda.student_crud.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
public interface StudentRepository extends JpaRepository<Student, Long> //Student - Entity , Integer - primary key type
{
 //JpaRepository is a interface provided by the spring data jpa with abstract methods , but Spring Data JPA
    //automatically provides the implementation at runtime using hibernate
    //Dynamic proxy Implementation happens here where springBoot finds the
    // 1.Entity class 2.Repository Interface 3.creates actual class and methods internally 4.connects to database using JPA & Hibernate
  //no methods required as JpaRepository already gives CRUD methods automatically like : save() , findAll() ,  deleteById() , findById()
}
