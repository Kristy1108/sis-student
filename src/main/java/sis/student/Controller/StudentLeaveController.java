package sis.student.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import sis.student.Entity.StudentLeave;
import sis.student.Service.StudentLeaveService;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@RestController
@CrossOrigin
@RequestMapping("/studentLeave")
public class StudentLeaveController {

    @Autowired
    private StudentLeaveService studentLeaveService;

    @PostMapping("/addStudentLeave")
    public StudentLeave postStudentLeaveDetails(
            @RequestParam("leaveCourse") String leaveCourse,
            @RequestParam("leaveName") String leaveName, // Now stores Student ID
            @RequestParam("leaveNoOfDay") String leaveNoOfDay,
            @RequestParam("leaveStartDay") String leaveStartDay,
            @RequestParam("leaveEndDay") String leaveEndDay,
            @RequestParam("leaveTypeOfLeave") String leaveTypeOfLeave,
            @RequestParam("leaveReasonForLeave") String leaveReasonForLeave,
            @RequestParam("leaveEnrollID") String leaveEnrollID,
            @RequestParam("file") MultipartFile file) throws IOException {

        StudentLeave studentLeave = new StudentLeave();
        studentLeave.setLeaveCourse(leaveCourse);
        studentLeave.setLeaveName(leaveName); // Stores Student ID
        studentLeave.setLeaveNoOfDay(leaveNoOfDay);
        studentLeave.setLeaveStartDay(leaveStartDay);
        studentLeave.setLeaveEndDay(leaveEndDay);
        studentLeave.setLeaveTypeOfLeave(leaveTypeOfLeave);
        studentLeave.setLeaveReasonForLeave(leaveReasonForLeave);
        studentLeave.setLeaveEnrollID(leaveEnrollID);

        // Convert MultipartFile to byte array
        byte[] fileData = file.getBytes();
        String fileName = file.getOriginalFilename();
        String contentType = file.getContentType();

        return studentLeaveService.saveStudentLeaveDetails(studentLeave, fileData, fileName, contentType);
    }

    @GetMapping("/getStudentLeaveDetails")
    public List<StudentLeave> getStudentLeaveDetails()
    {
        return studentLeaveService.getAllStudentLeaveDetails();
    }

    @GetMapping("/getStudentLeaveByID/{id}")
    public StudentLeave fetchDetailsById(@PathVariable int id)
    {
        return studentLeaveService.getStudentLeaveDetailsById(id);
    }

    @PutMapping("/updateStudentLeave/{id}")
    public StudentLeave updateStudentLeaveDetails(@PathVariable int id, @RequestBody StudentLeave studentLeave) {
        studentLeave.setId(id);
        return studentLeaveService.updateStudentLeaveDetails(studentLeave);
    }

    @DeleteMapping("/deleteStudentLeave/{id}")
    public String deleteDetails(@PathVariable int id)
    {
        return studentLeaveService.deleteStudentLeaveDetails(id);
    }

    @GetMapping("/getStudentLeaveDetails/{leaveEnrollID}/{leaveName}/{leaveStartDay}")
    public ResponseEntity<StudentLeave> getLeaveEnrollIDAndLeaveNameAndLeaveStartDay(@PathVariable String leaveEnrollID, @PathVariable String leaveName, @PathVariable String leaveStartDay) {
        StudentLeave studentLeave = studentLeaveService.getLeaveEnrollIDAndLeaveNameAndLeaveStartDay(leaveEnrollID, leaveName, leaveStartDay);
        if (studentLeave != null) {
            return new ResponseEntity<>(studentLeave, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @DeleteMapping("/deleteStudentLeave/{leaveEnrollID}/{leaveName}/{leaveStartDay}")
    public ResponseEntity<String> deleteStudentLeave(
            @PathVariable String leaveEnrollID,
            @PathVariable String leaveName,
            @PathVariable String leaveStartDay) {

        boolean isDeleted = studentLeaveService.deleteStudentLeaveDetails(leaveEnrollID, leaveName, leaveStartDay);

        if (isDeleted) {
            return new ResponseEntity<>("Leave record deleted successfully!", HttpStatus.OK);
        } else {
            return new ResponseEntity<>("Leave record not found!", HttpStatus.NOT_FOUND);
        }
    }

}
