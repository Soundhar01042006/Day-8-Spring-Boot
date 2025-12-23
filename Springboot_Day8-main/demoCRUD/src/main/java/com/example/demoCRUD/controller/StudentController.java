package com.example.demoCRUD.controller;

import com.example.demoCRUD.model.Student;
import com.example.demoCRUD.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class StudentController {
    @Autowired
    StudentService stc;

    @GetMapping("Students")
    public List<Student> getStudents(){
        return stc.getStudents();
    }
    @GetMapping("Students/{rollno}")
    public Student getStudentByRollno(@PathVariable("rollno") int rollno){
        return stc.getStudentByRollno(rollno);
    }
    @PostMapping("Students")
    public String setStudents(@RequestBody Student stu){
        return stc.setStudents(stu);
    }
    @PutMapping("Students")
    public String updateStudent(@RequestBody Student stu){
        return stc.updateStudent(stu);

    }
    @DeleteMapping("Students/{rno}")
    public String deleteStudent(@PathVariable int rno){
        return stc.deleteStudent(rno);
    }

}
