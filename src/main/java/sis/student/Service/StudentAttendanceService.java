package sis.student.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import sis.student.Entity.StudentAttendance;
import sis.student.Repository.StudentAttendanceRepo;
import jakarta.transaction.Transactional;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class StudentAttendanceService {

    @Autowired
    private StudentAttendanceRepo studentAttendanceRepo;

    public StudentAttendance saveStudentAttendanceDetails(StudentAttendance studentAttendance)
    {
        return studentAttendanceRepo.save(studentAttendance);
    }

    public List<StudentAttendance> getAllStudentAttendanceDetails()
    {
        return studentAttendanceRepo.findAll();
    }

    public StudentAttendance getStudentAttendanceDetailsById(long id)
    {
        return studentAttendanceRepo.findById(id).orElse(null);
    }

    public StudentAttendance updateStudentAttendanceDetails(StudentAttendance studentAttendance)
    {
        StudentAttendance updateStudentAttendance = studentAttendanceRepo.findById(studentAttendance.getId()).orElse(null);
        if(updateStudentAttendance != null)
        {
            updateStudentAttendance.setStdAtdName(studentAttendance.getStdAtdName());
            updateStudentAttendance.setStdAtdDate(studentAttendance.getStdAtdDate());
            updateStudentAttendance.setStdAtdCourse(studentAttendance.getStdAtdCourse());
            updateStudentAttendance.setStdAtdID(studentAttendance.getStdAtdID());
            updateStudentAttendance.setStdAtdSemester(studentAttendance.getStdAtdSemester());
            updateStudentAttendance.setStdAtdStatus(studentAttendance.getStdAtdStatus());

            studentAttendanceRepo.save(updateStudentAttendance);
            return updateStudentAttendance;
        }

        return null;
    }
    public String deleteStudentAttendanceDetails(long id)
    {
        studentAttendanceRepo.deleteById(id);
        return "deleted!" + id;
    }

    public List<StudentAttendance> getAttendanceByIntakeAndName(String stdAtdEnrollDateProgCode, String stdAtdCourse, String stdAtdName) {
        return studentAttendanceRepo.findByStdAtdEnrollDateProgCodeAndStdAtdCourseAndStdAtdName(stdAtdEnrollDateProgCode, stdAtdCourse, stdAtdName);
    }

    public List<StudentAttendance> getAttendanceByEnrollDateProgCodeAndCourseAndDate(String stdAtdEnrollDateProgCode, String stdAtdCourse, String stdAtdDate)
    {
        return studentAttendanceRepo.findByStdAtdEnrollDateProgCodeAndStdAtdCourseAndStdAtdDate(stdAtdEnrollDateProgCode, stdAtdCourse, stdAtdDate);
    }

    public void deleteStudentAttendanceByStdAtdEnrollDateProgCodeAndStdAtdCourse(String stdAtdEnrollDateProgCode , String stdAtdCourse ) {
        studentAttendanceRepo.deleteByStdAtdEnrollDateProgCodeAndStdAtdCourse(stdAtdEnrollDateProgCode, stdAtdCourse);
    }

    public List<Long> getIdsByEnrollDateProgCodeAndCourseAndStdAtdDate(String stdAtdEnrollDateProgCode, String stdAtdCourse, String stdAtdDate) {
        return studentAttendanceRepo.findIdsByEnrollDateProgCodeAndCourseAndStdAtdDate(stdAtdEnrollDateProgCode, stdAtdCourse, stdAtdDate);
    }

    public StudentAttendance addOrUpdateStudentAttendance(Long id, StudentAttendance studentAttendance) {
        if (id != null && studentAttendanceRepo.existsById(id)) {
            StudentAttendance existingAttendance = studentAttendanceRepo.findById(id).orElse(null);
            if (existingAttendance != null) {
                existingAttendance.setStdAtdName(studentAttendance.getStdAtdName());
                existingAttendance.setStdAtdDate(studentAttendance.getStdAtdDate());
                existingAttendance.setStdAtdCourse(studentAttendance.getStdAtdCourse());
                existingAttendance.setStdAtdStatus(studentAttendance.getStdAtdStatus());
                existingAttendance.setStdAtdID(studentAttendance.getStdAtdID());
                existingAttendance.setStdAtdSemester(studentAttendance.getStdAtdSemester());
                return studentAttendanceRepo.save(existingAttendance);
            }
        }
        return studentAttendanceRepo.save(studentAttendance);
    }

    public StudentAttendance updateStudentAttendanceFields(Long id, StudentAttendance studentAttendance) {
        StudentAttendance existingAttendance = studentAttendanceRepo.findById(id).orElse(null);
        if (existingAttendance != null) {
            if (studentAttendance.getStdAtdName() != null) {
                existingAttendance.setStdAtdName(studentAttendance.getStdAtdName());
            }
            if (studentAttendance.getStdAtdID() != null) {
                existingAttendance.setStdAtdID(studentAttendance.getStdAtdID());
            }
            if (studentAttendance.getStdAtdStatus() != null) {
                existingAttendance.setStdAtdStatus(studentAttendance.getStdAtdStatus());
            }
            return studentAttendanceRepo.save(existingAttendance);
        }
        return null;
    }

    @Transactional
    public void updateStatusToNull(String stdAtdEnrollDateProgCode, String attendanceStudentName) {
        studentAttendanceRepo.updateStatusToNull(stdAtdEnrollDateProgCode, attendanceStudentName);
    }

    public List<StudentAttendance> getAttendanceByEnrollDateProgCodeAndCourse(String stdAtdEnrollDateProgCode, String stdAtdCourse) {
        return studentAttendanceRepo.findByStdAtdEnrollDateProgCodeAndStdAtdCourse(stdAtdEnrollDateProgCode, stdAtdCourse);
    }

    @Transactional
    public void updateAttendanceStatusAndFields(String stdAtdEnrollDateProgCode, String stdAtdCourse, Long studentId, String stdAtdName, String stdAtdID, String stdAtdStatus) {
        // Step 1: Update status to NULL
        studentAttendanceRepo.updateStatusToNull(stdAtdEnrollDateProgCode, stdAtdCourse);

        // Step 2: Update student attendance fields (Ensure ID is valid)
        studentAttendanceRepo.updateStudentAttendanceFields(studentId, stdAtdName, stdAtdID, stdAtdStatus);
    }

    public List<StudentAttendance> getStudentAttendanceByStdID(String stdAtdID) {
        return studentAttendanceRepo.findByStdAtdID(stdAtdID);
    }

}
