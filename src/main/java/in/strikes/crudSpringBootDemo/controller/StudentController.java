package in.strikes.crudSpringBootDemo.controller;

import in.strikes.crudSpringBootDemo.entity.Student;
import in.strikes.crudSpringBootDemo.service.StudentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static org.springframework.http.ResponseEntity.*;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    // CREATE
    @PostMapping("/create")
    public ResponseEntity<Student> createStudent(@RequestBody Student student) {
        Student createStudent = studentService.createStudent(student);
        return status(HttpStatus.CREATED).body(createStudent);
    }

    // READ ONE - Now uses instance method
    @GetMapping("/get/{id}")
    public ResponseEntity<Student> getStudent(@PathVariable Long id) {
        Student studentResp = studentService.getStudent(id); // FIXED: Removed static call
        if (studentResp == null) {
            return notFound().build();
        }
        return ok(studentResp);
    }

    // READ ALL - Now uses instance method
    @GetMapping("/getAll")
    public ResponseEntity<List<Student>> getAllStudent() {
        List<Student> studentList = studentService.getAllStudent(); // FIXED: Removed static call
        return ok(studentList);
    }

    // UPDATE
    @PutMapping("/update/{id}")
    public ResponseEntity<Student> updateStudent(
            @PathVariable Long id,
            @RequestBody Student studentReq) {

        Student studentResp = studentService.updateStudent(id, studentReq);

        if (studentResp == null) {
            return notFound().build();
        }
        return ok(studentResp);
    }

    // HARD DELETE
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteStudent(@PathVariable Long id) {
        boolean isDeleted = studentService.deleteStudent(id);

        if (!isDeleted) {
            return status(HttpStatus.NOT_FOUND).build();
        }
        return ok("record deleted");
    }

    // SOFT DELETE
    @PatchMapping("/delete-soft/{id}")
    public ResponseEntity<String> deleteStudentSoftly(@PathVariable Long id) {
        Boolean isDeleted = studentService.deleteStudentSoftly(id);
        if (!isDeleted) {
            return notFound().build();
        }
        return ok("record deleted");
    }
}