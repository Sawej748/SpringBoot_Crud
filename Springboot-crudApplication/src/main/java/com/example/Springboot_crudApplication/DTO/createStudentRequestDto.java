package com.example.Springboot_crudApplication.DTO;

import jakarta.validation.constraints.*;
import org.aspectj.bridge.Message;

public class createStudentRequestDto {

    @NotBlank(message = "name cannot be blank / null or empty")
    @Size(min = 2 ,  max = 50 , message = "name character must be 2 to  50")
    private String name;

    @NotNull(message = "age is required")
    @Min(value=14,message = "student age must be atleast 14 years")
    private int age;

    @NotBlank(message = "email cannot be blank")
    @Email(message = "email must be valid")
    private String email;

    @NotBlank
    private String  subject;

    @NotNull(message = "rollno is required")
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
