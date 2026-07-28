package com.example.Springboot_crudApplication.DTO;

import jakarta.validation.constraints.*;
import org.aspectj.bridge.Message;

public class createStudentRequestDto {

    @NotBlank
    private String name;
    @Min(value=18)
    private int age;
    @Email
    private String email;
    @NotBlank
    private String  subject;
    @NotNull
    private int rollno;

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getRollno() {
        return rollno;
    }

    public void setRollno(int rollno) {
        this.rollno = rollno;
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }
}
