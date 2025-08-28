package com.sony.firstproject.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Entity
@Table(name="student")
@Setter
@Getter
public class StudentEntity {
    @Id
    private int studentid;
    @Column
    private String fname;
    private String lname;
    private Date dob;

}
