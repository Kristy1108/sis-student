package sis.student.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import sis.student.Entity.StudentAttendance;
import sis.student.Service.StudentAttendanceService;

import java.util.List;
import java.util.Map;

@RestController
@CrossOrigin
@RequestMapping("/studentAttendance")
public class StudentAttendanceController {

    @Autowired
    private StudentAttendanceService studentAttendanceService;

    @PostMapping("/addStudentAttendance")
    public StudentAttendance postStudentAttendanceDetails(@RequestBody StudentAttendance studentAttendance)
    {
        return studentAttendanceService.saveStudentAttendanceDetails(studentAttendance);
    }

    @GetMapping("/getStudentAttendanceDetails")
    public List<StudentAttendance> getStudentAttendanceDetails()
    {
        return studentAttendanceService.getAllStudentAttendanceDetails();
    }

    @GetMapping("/getStudentAttendanceByID/{id}")
    public StudentAttendance fetchDetailsById(@PathVariable long id)
    {
        return studentAttendanceService.getStudentAttendanceDetailsById(id);
    }

    @PutMapping("/updateStudentAttendance/{id}")
    public StudentAttendance updateStudentAttendanceDetails(@PathVariable long id, @RequestBody StudentAttendance studentAttendance) {
        // Set the ID of the teacher object before updating
        studentAttendance.setId(id);
        return studentAttendanceService.updateStudentAttendanceDetails(studentAttendance);
    }

    @DeleteMapping("/deleteStudentAttendance/{id}")
    public String deleteDetails(@PathVariable long id)
    {
        return studentAttendanceService.deleteStudentAttendanceDetails(id);
    }

    @GetMapping("/getAttendanceByCourseAndName/{EnrollCode}/{course}/{stdAtdName}")
    public List<StudentAttendance> getAttendanceByEnrollCodeAndCourseAndName(@PathVariable String EnrollCode, @PathVariable String course, @PathVariable String stdAtdName) {
        return studentAttendanceService.getAttendanceByIntakeAndName(EnrollCode, course, stdAtdName);
    }

    @GetMapping("/getAttendanceReportView/{enrollCode}/{course}/{stdAtdDate}")
    public List<StudentAttendance> getAttendanceByEnrollCodeAndCourse(@PathVariable String enrollCode, @PathVariable String course, @PathVariable String stdAtdDate)
    {
        return studentAttendanceService.getAttendanceByEnrollDateProgCodeAndCourseAndDate(enrollCode, course, stdAtdDate);
    }

    @DeleteMapping("/deleteStdAtd/{stdAtdEnrollDateProgCode}/{stdAtdCourse}")
    public void deleteStudentAttendanceByStdAtdEnrollDateProgCodeAndStdAtdCourse(
            @PathVariable String stdAtdEnrollDateProgCode,
            @PathVariable String stdAtdCourse) {
        studentAttendanceService.deleteStudentAttendanceByStdAtdEnrollDateProgCodeAndStdAtdCourse(stdAtdEnrollDateProgCode, stdAtdCourse);
    }

    @GetMapping("/getIdsByEnrollDateProgCodeAndCourse/{stdAtdEnrollDateProgCode}/{stdAtdCourse}/{stdAtdDate}")
    public ResponseEntity<List<Long>> getIdsByEnrollDateProgCodeAndCourseAndDate(
            @PathVariable String stdAtdEnrollDateProgCode,
            @PathVariable String stdAtdCourse,
            @PathVariable String stdAtdDate) {
        List<Long> ids = studentAttendanceService.getIdsByEnrollDateProgCodeAndCourseAndStdAtdDate(stdAtdEnrollDateProgCode, stdAtdCourse, stdAtdDate);
        return new ResponseEntity<>(ids, HttpStatus.OK);
    }

    @PostMapping("/addOrUpdateStudentAttendance/{id}")
    public ResponseEntity<StudentAttendance> addOrUpdateStudentAttendance(@PathVariable Long id, @RequestBody StudentAttendance studentAttendance) {
        StudentAttendance savedAttendance = studentAttendanceService.addOrUpdateStudentAttendance(id, studentAttendance);
        return new ResponseEntity<>(savedAttendance, HttpStatus.OK);
    }

    @PutMapping("/updateStudentAttendanceFields/{id}")
    public ResponseEntity<StudentAttendance> updateStudentAttendanceFields(@PathVariable Long id, @RequestBody StudentAttendance studentAttendance) {
        StudentAttendance updatedAttendance = studentAttendanceService.updateStudentAttendanceFields(id, studentAttendance);
        if (updatedAttendance != null) {
            return new ResponseEntity<>(updatedAttendance, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @PutMapping("/updateStatusToNull/{stdAtdEnrollDateProgCode}/{stdAtdCourse}")
    public ResponseEntity<Void> updateStatusToNull(@PathVariable String stdAtdEnrollDateProgCode, @PathVariable String stdAtdCourse) {
        studentAttendanceService.updateStatusToNull(stdAtdEnrollDateProgCode, stdAtdCourse);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/getAttendanceByEnrollDateProgCodeAndCourse/{stdAtdEnrollDateProgCode}/{stdAtdCourse}")
    public ResponseEntity<List<StudentAttendance>> getAttendanceByEnrollDateProgCodeAndCourse(@PathVariable String stdAtdEnrollDateProgCode, @PathVariable String stdAtdCourse) {
        List<StudentAttendance> attendanceList = studentAttendanceService.getAttendanceByEnrollDateProgCodeAndCourse(stdAtdEnrollDateProgCode, stdAtdCourse);
        return new ResponseEntity<>(attendanceList, HttpStatus.OK);
    }

    @PutMapping("/updateAttendance/{stdAtdEnrollDateProgCode}/{stdAtdCourse}/{studentId}")
    public ResponseEntity<Void> updateAttendance(
            @PathVariable String stdAtdEnrollDateProgCode,
            @PathVariable String stdAtdCourse,
            @PathVariable Long studentId,
            @RequestBody Map<String, String> requestData) {

        String stdAtdName = requestData.get("stdAtdName");
        String stdAtdID = requestData.get("stdAtdID");
        String stdAtdStatus = requestData.get("stdAtdStatus");

        studentAttendanceService.updateAttendanceStatusAndFields(stdAtdEnrollDateProgCode, stdAtdCourse, studentId, stdAtdName, stdAtdID, stdAtdStatus);

        return ResponseEntity.ok().build();
    }

    @GetMapping("/getStudentAttendanceByStdID/{stdAtdID}")
    public ResponseEntity<List<StudentAttendance>> getStudentAttendanceByStdID(@PathVariable String stdAtdID) {
        List<StudentAttendance> attendanceList = studentAttendanceService.getStudentAttendanceByStdID(stdAtdID);
        return new ResponseEntity<>(attendanceList, HttpStatus.OK);
    }

}
