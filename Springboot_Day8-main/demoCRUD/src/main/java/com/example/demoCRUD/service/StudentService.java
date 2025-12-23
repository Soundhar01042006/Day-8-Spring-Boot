package com.example.demoCRUD.service;

import com.example.demoCRUD.model.Student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Service
public class StudentService {

    List<Student> s = new
            ArrayList<>( Arrays.asList( new Student(1,"tej","java"),new Student(2,"Ram","python")));

    public List<Student> getStudents(){
        return s;
    }
    public Student getStudentByRollno(int rollno){
        int index = 0;
        for(int i =0;i<s.size();i++){
            if(s.get(i).getRno()==rollno){
                index =i;
                break;
            }
        }
        return s.get(index);
    }
    public String setStudents(Student stu){
        s.add(stu);
        return "Success";
    }

    public String updateStudent(Student stu) {
        int index = 0;
        boolean found= false;
        for(int i =0;i<s.size();i++) {
            if (s.get(i).getRno() == stu.getRno()) {
                index = i;
                found= true;
                break;
            }
        }
        if(found){
            s.set(index,stu);
            return "update has done";
        }
        else{
            return "no such object";
        }
    }

    public String deleteStudent(int rno) {
        int index = 0;
        boolean found= false;
        for(int i =0;i<s.size();i++) {
            if (s.get(i).getRno() == rno) {
                index = i;
                found = true;
                break;
            }
        }
        if(found){
            s.remove(index);
            return "deleted Successfully";
        }
        else{
            return "no such objects";
        }
    }
}
