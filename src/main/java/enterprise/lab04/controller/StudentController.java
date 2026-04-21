package enterprise.lab04.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import enterprise.lab04.model.Student;
import enterprise.lab04.repository.StudentRepository;

@RestController
@RequestMapping("/student")
public class StudentController {

    @Autowired
    StudentRepository studentRepository;

    @PostMapping("/add")
    public void addStudent(@RequestBody Student student) {
        studentRepository.save(student);
    }

    @GetMapping("/all")
    public List<Student> getStudent() {
        return studentRepository.findAll();
    }

    @DeleteMapping("/delete/{id}")
    public void deleteStudentById(@PathVariable("id") Integer id) {
        studentRepository.deleteById(id);
    }
    
    @GetMapping("/{id}")
    public Student getStudentById(@PathVariable("id") Integer id) {
        return studentRepository.findById(id).orElse(null);
    }
    
    @PutMapping("/update/{id}")
    public Student updateStudentById(@PathVariable("id") Integer id, @RequestBody Student updatedStudent) {
        return studentRepository.findById(id).map(existingStudent -> {
            updatedStudent.setId(id);
            return studentRepository.save(updatedStudent);
        }).orElse(null); 
    }
    
    @Transactional
    @DeleteMapping("/deleteByName/{name}")
    public void deleteStudentByName(@PathVariable("name") String name) {
        studentRepository.deleteByName(name);
    }

}