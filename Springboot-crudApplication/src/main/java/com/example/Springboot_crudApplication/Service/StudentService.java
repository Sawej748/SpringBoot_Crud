package com.example.Springboot_crudApplication.Service;

import com.example.Springboot_crudApplication.Entity.Student;
import com.example.Springboot_crudApplication.Repository.StudentRepository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

    // dependency Injection
    StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }


    // method for create student
    public Student createStudent(Student studentReq) {
        Student studentResp = studentRepository.save(studentReq);
        return studentResp;
    }

    //method for getstudent by id
    public Student getStudent(Long id) {
        Optional<Student> studentResp = studentRepository.findById(id);
        if (studentResp.isPresent()) {
            return studentResp.get();
        }
            return null;
    }

    // method for getAll student
    public List<Student> getAllStudent() {
        List<Student> studentList = studentRepository.findAll();
        return studentList;
    }

    // method for upadate student by id
    public Student updateStudent(Long id,Student studentReq) {
        Optional<Student> existingStudent = studentRepository.findById(id);
        if(existingStudent.isEmpty()){
            return null;
        }
       Student studentToSave = existingStudent.get();
        studentToSave.setName(studentReq.getName());
        studentToSave.setAge(studentReq.getAge());
        studentToSave.setEmail(studentReq.getEmail());
        studentToSave.setRollno(studentReq.getRollno());
        studentToSave.setSubject(studentReq.getSubject());
        return  studentRepository.save(studentToSave);

    }

    //method for deleted student by id
    public String deleteStudent(Long id){
        if(studentRepository.existsById(id)){
            studentRepository.deleteById(id);
            return "deleted successfully";
        }
        return "not found";
    }

    //method for deleted Allstudent
    public String deleteAllStudent(){
        if(studentRepository.count()==0){
            return "not found";
        }
        studentRepository.deleteAll();
        return "deleted successfully";

    }
}

