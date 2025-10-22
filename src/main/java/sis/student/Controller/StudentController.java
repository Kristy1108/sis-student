package sis.student.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import sis.student.Entity.Student;
import sis.student.Service.StudentService;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@CrossOrigin
@RequestMapping("/student")
public class StudentController {

    @Autowired
    private StudentService studentService;

    @PostMapping("/addStudent")
    public Student postStudentDetails(@RequestBody Student student)
    {
        return studentService.saveStudentDetails(student);
    }

    @GetMapping("/getStudentDetails")
    public List<Student> getStudentDetails()
    {
        return studentService.getAllStudentDetails();
    }

    @GetMapping("/getStudentByID/{id}")
    public Student fetchDetailsById(@PathVariable int id)
    {
        return studentService.getStudentDetailsById(id);
    }

    @PutMapping("/updateStudent/{id}")
    public Student updateStudentDetails(@PathVariable int id, @RequestBody Student student) {
        // Set the ID of the teacher object before updating
        student.setId(id);
        return studentService.updateStudentDetails(student);
    }

    @PutMapping("/updatePassword/{id}")
    public ResponseEntity<?> updateStudentDetails(@PathVariable long id, @RequestBody Student student) {
        try {
            // Retrieve the existing student details
            Student existingStudent = studentService.getStudentDetailsById(id);

            // Check if the student exists
            if (existingStudent == null) {
                return ResponseEntity.notFound().build();
            }

            // Update the password
            existingStudent.setStudentPasswd(student.getStudentPasswd());

            // Save the updated student details
            studentService.updatePasswordAndLoginStatus(id, student.getStudentPasswd());

            return ResponseEntity.ok().body("Password updated successfully!");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Failed to update password: " + e.getMessage());
        }
    }

    @DeleteMapping("/deleteStudent/{id}")
    public String deleteDetails(@PathVariable int id)
    {
        return studentService.deleteStudentDetails(id);
    }

    @GetMapping("/countStudent")
    public long countStudent() {
        return studentService.countStudent();
    }

    @GetMapping("/student-info")
    public ResponseEntity<List<Object[]>> getStudentInfo() {
        List<Object[]> studentInfoList  = studentService.findStudentInfo();
        return ResponseEntity.ok(studentInfoList);
    }

    @GetMapping("/student-info/{studentIntake}")
    public ResponseEntity<List<Object[]>> getStudentByIntake(@PathVariable String studentIntake) {
        List<Object[]> studentInfoList = studentService.findInfoByStudentIntake(studentIntake);
        if (studentInfoList.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(studentInfoList);
    }

    @GetMapping("/getStudentIDInfo/{studentNewStdID}")
    public List<Student> findByStudentNewStdID(@PathVariable String studentNewStdID) {
        return studentService.findByStudentNewStdID(studentNewStdID);
    }

    @GetMapping("/byCourseAndIntake/{studentProgram}/{studentIntake}")
    public List<Student> getStudentsByProgramAndIntake(
            @PathVariable String studentProgram,
            @PathVariable String studentIntake) {
        return studentService.getStudentsByProgramAndIntake(studentProgram, studentIntake);
    }

    @GetMapping("/student-program-enroll-date")
    public ResponseEntity<List<Map<String, String>>> getStudentProgramAndIntake() {
        List<Map<String, String>> results = studentService.getStudentProgramAndIntake();
        return ResponseEntity.ok(results);
    }

    @GetMapping("/total-intakes-by-program")
    public ResponseEntity<List<Map<String, Object>>> getTotalIntakesByProgram() {
        List<Map<String, Object>> results = studentService.getTotalIntakesByProgram();
        return ResponseEntity.ok(results);
    }

    @GetMapping("/studentDownload/{studentNewStdID}")
    public ResponseEntity<ByteArrayResource> getImageByStudentNewStdID(@PathVariable String studentNewStdID) {
        Optional<Student> optionalFile = studentService.getImageByStudentNewStdID(studentNewStdID);
        if (optionalFile.isPresent()) {
            Student fileUpload = optionalFile.get();
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.parseMediaType(fileUpload.getContentType()));
            headers.setContentDisposition(ContentDisposition.attachment().filename(fileUpload.getFileName()).build());
            ByteArrayResource resource = new ByteArrayResource(fileUpload.getFileData());
            return ResponseEntity.ok()
                    .headers(headers)
                    .contentLength(fileUpload.getFileData().length)
                    .body(resource);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping("/studentAddFile/{studentNewStdID}")
    public ResponseEntity<String> uploadFileBystudentUsername(@PathVariable String studentNewStdID, @RequestParam("file") MultipartFile file) {
        try {
            Student uploadedFile = studentService.uploadFileByStudentNewStdID(studentNewStdID, file);
            String message = "File uploaded successfully";
            HttpStatus httpStatus = HttpStatus.CREATED;
            return new ResponseEntity<>(message, httpStatus);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Failed to upload file");
        }
    }

    @GetMapping("/getStudentDetails/{studentNewStdID}")
    public ResponseEntity<Student> getstudentDetails(@PathVariable String studentNewStdID) {
        Student student = studentService.getStudentDetailsByStudentNewStdID(studentNewStdID);
        if (student != null) {
            return new ResponseEntity<>(student, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND); // Return 404 if not found
        }
    }

    @PostMapping("/smartAddStudent")
    public ResponseEntity<?> smartAddStudent(@RequestBody Student student) {
        try {
            Student saved = studentService.handleStudentInsert(student);
            return ResponseEntity.ok(saved);
        } catch (RuntimeException ex) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body(ex.getMessage());
        }
    }

    @PutMapping("/deleteStudentFile/{studentNewStdID}")
    public ResponseEntity<String> deleteemployeeFile(@PathVariable String studentNewStdID) {
        Student updatedemployee = studentService.deleteemployeeFileByUsername(studentNewStdID);
        if (updatedemployee != null) {
            return ResponseEntity.ok("Profile picture deleted successfully");
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("employee not found");
        }
    }

}
