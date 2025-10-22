package sis.student.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import sis.student.Entity.StudentLeave;
import sis.student.Repository.StudentLeaveRepo;

import java.util.List;
import java.util.Optional;

@Service
public class StudentLeaveService {

    @Autowired
    private StudentLeaveRepo studentLeaveRepo;

    public StudentLeave saveStudentLeaveDetails(StudentLeave studentLeave, byte[] fileData, String fileName, String contentType) {
        studentLeave.setFileData(fileData);
        studentLeave.setFileName(fileName);
        studentLeave.setContentType(contentType);
        return studentLeaveRepo.save(studentLeave);
    }

    public List<StudentLeave> getAllStudentLeaveDetails()
    {
        return studentLeaveRepo.findAll();
    }

    public StudentLeave getStudentLeaveDetailsById(int id)
    {
        return studentLeaveRepo.findById(id).orElse(null);
    }

    public StudentLeave updateStudentLeaveDetails(StudentLeave studentLeave)
    {
        StudentLeave updateStudentLeave = studentLeaveRepo.findById(studentLeave.getId()).orElse(null);
        if(updateStudentLeave != null)
        {
            updateStudentLeave.setLeaveIntake(studentLeave.getLeaveIntake());
            updateStudentLeave.setLeaveCourse(studentLeave.getLeaveCourse());
            updateStudentLeave.setLeaveName(studentLeave.getLeaveName());
            updateStudentLeave.setLeaveNoOfDay(studentLeave.getLeaveNoOfDay());
            updateStudentLeave.setLeaveStartDay(studentLeave.getLeaveStartDay());
            updateStudentLeave.setLeaveEndDay(studentLeave.getLeaveEndDay());
            updateStudentLeave.setLeaveTypeOfLeave(studentLeave.getLeaveTypeOfLeave());
            updateStudentLeave.setLeaveReasonForLeave(studentLeave.getLeaveReasonForLeave());
            updateStudentLeave.setLeaveEnrollID(studentLeave.getLeaveEnrollID());
            updateStudentLeave.setLeaveEnrollID(studentLeave.getLeaveEnrollID());

            studentLeaveRepo.save(updateStudentLeave);
            return updateStudentLeave;
        }

        return null;
    }

    public String deleteStudentLeaveDetails(int id)
    {
        studentLeaveRepo.deleteById(id);
        return "deleted!" + id;
    }

    public StudentLeave getLeaveEnrollIDAndLeaveNameAndLeaveStartDay(String leaveEnrollID, String leaveName, String leaveStartDay) {
        Optional<StudentLeave> studentLeave = studentLeaveRepo.findByLeaveEnrollIDAndLeaveNameAndLeaveStartDay(leaveEnrollID, leaveName, leaveStartDay);
        return studentLeave.orElse(null); // Return null if student is not found
    }

    public boolean deleteStudentLeaveDetails(String leaveEnrollID, String leaveName, String leaveStartDay) {
        Optional<StudentLeave> studentLeave = studentLeaveRepo.findByLeaveEnrollIDAndLeaveNameAndLeaveStartDay(leaveEnrollID, leaveName, leaveStartDay);

        if (studentLeave.isPresent()) {
            studentLeaveRepo.delete(studentLeave.get());
            return true;
        }

        return false;
    }
}
