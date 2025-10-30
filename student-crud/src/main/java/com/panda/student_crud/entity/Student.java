// this is the class that will be mapped to a database table using JPA
package com.panda.student_crud.entity;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Entity //marks this class as a database table
@Table(name = "students") //custom table name
@Data //lombok-generates getter,setter,toString,equals,hashcode
@NoArgsConstructor //creates empty constructor
@AllArgsConstructor // Create constructor with all fields
public class Student {
    @Id //marks primary key column
    @GeneratedValue(strategy = GenerationType.IDENTITY) //Auto-increment Id
    private Long id;
    @Column(nullable = false) // Adds constraints to columns
    private String name;
    @Column(nullable = false , unique = true) //unique prevents duplicates
    private String email;
    private String course;
    @Column(nullable = false , unique = true)
    private Long phone_no;
}
