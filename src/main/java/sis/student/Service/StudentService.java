package sis.student.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import sis.student.Entity.Student;
import sis.student.Repository.StudentRepo;

import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
public class StudentService {

    @Autowired
    private StudentRepo studentRepo;

    public Student saveStudentDetails(Student student)
    {
        /*if (student.getStudentNewStdID() == null || student.getStudentNewStdID().isEmpty()) {
            student.setStudentNewStdID(generateNewStudentID());
        }*/
        return studentRepo.save(student);
    }

    private String generateNewStudentID(String prefix) {
        List<String> existingIDs = studentRepo.findAllStudentNewIDs();

        // Match IDs that start with "ST" and are followed by 5 digits
        List<String> validIDs = existingIDs.stream()
                .filter(id -> id.startsWith(prefix) && id.length() == 7 && id.substring(prefix.length()).matches("\\d{5}"))
                .toList();

        if (validIDs.isEmpty()) {
            return prefix + "00001";
        } else {
            String highestID = validIDs.stream().max(String::compareTo).orElse(prefix + "00000");
            int numericPart = Integer.parseInt(highestID.substring(prefix.length()));
            return String.format("%s%05d", prefix, numericPart + 1);
        }
    }

    public List<Student> getAllStudentDetails()
    {
        return studentRepo.findAll();
    }

    public Student getStudentDetailsById(long id)
    {
        return studentRepo.findById(id).orElse(null);
    }

    public Student updateStudentDetails(Student student)
    {
        Student updateStudent = studentRepo.findById(student.getId()).orElse(null);
        if(updateStudent != null)
        {
            updateStudent.setStudentNewStdID(student.getStudentNewStdID());
            updateStudent.setStudentProgram(student.getStudentProgram());
            updateStudent.setStudentSalesPerson(student.getStudentSalesPerson());
            updateStudent.setStudentClassMethod(student.getStudentClassMethod());
            updateStudent.setStudentCoursePackages(student.getStudentCoursePackages());
            updateStudent.setStudentDisease(student.getStudentDisease());
            updateStudent.setStudentName(student.getStudentName());
            updateStudent.setStudentMalaysiaIC(student.getStudentMalaysiaIC());
            updateStudent.setStudentOldStdID(student.getStudentOldStdID());
            updateStudent.setStudentMobile1(student.getStudentMobile1());
            updateStudent.setStudentMobile2(student.getStudentMobile2());
            updateStudent.setStudentEmail1(student.getStudentEmail1());
            updateStudent.setStudentEmail2(student.getStudentEmail2());
            updateStudent.setStudentBirthDate(student.getStudentBirthDate());
            updateStudent.setStudentAge(student.getStudentAge());
            updateStudent.setStudentAdress(student.getStudentAdress());
            updateStudent.setStudentPrtName1(student.getStudentPrtName1());
            updateStudent.setStudentPrtName2(student.getStudentPrtName2());
            updateStudent.setStudentPrtIC1(student.getStudentPrtIC1());
            updateStudent.setStudentPrtIC2(student.getStudentPrtIC2());
            updateStudent.setStudentPrtMobile1(student.getStudentPrtMobile1());
            updateStudent.setStudentPrtMobile2(student.getStudentPrtMobile2());
            updateStudent.setStudentPrtMobile3(student.getStudentPrtMobile3());
            updateStudent.setStudentPrtMobile4(student.getStudentPrtMobile4());
            updateStudent.setStudentPrtEmail1(student.getStudentPrtEmail1());
            updateStudent.setStudentPrtEmail2(student.getStudentPrtEmail2());
            updateStudent.setStudentEnrollDate(student.getStudentEnrollDate());
            updateStudent.setStudentPasswd(student.getStudentPasswd());
            updateStudent.setStudentIntake(student.getStudentIntake());
            updateStudent.setStudentStatus(student.getStudentStatus());
            updateStudent.setStudentNotes(student.getStudentNotes());
            updateStudent.setStudentCompleted(student.getStudentCompleted());
            updateStudent.setStudentTotalPoints(student.getStudentTotalPoints());
            updateStudent.setSpmSubject(student.getSpmSubject());
            updateStudent.setSpmGrade(student.getSpmGrade());

            studentRepo.save(updateStudent);
            return updateStudent;
        }

        return null;
    }

    public void updatePasswordAndLoginStatus(Long studentId, String newPassword) {
        // Retrieve the student from the repository
        Student student = studentRepo.findById(studentId).orElse(null);
        if (student != null) {
            student.setStudentPasswd(newPassword);
            student.setLoginStatus("No"); // Update loginStatus to "No"
            // Save the updated student entity
            studentRepo.save(student);
        }
    }

    public String deleteStudentDetails(long id)
    {
        studentRepo.deleteById(id);
        return "deleted!" + id;
    }

    public long countStudent() {
        return studentRepo.count();
    }

    public List<Object[]> findStudentInfo() {
        return studentRepo.findStudentInfo();
    }

    public List<Object[]> findInfoByStudentIntake(String studentIntake) {
        return studentRepo.findInfoByStudentIntake(studentIntake);
    }

    public List<Student> findByStudentNewStdID(String studentNewStdID) {
        return studentRepo.findByStudentNewStdID(studentNewStdID);
    }

    public Optional<Student> getImageByStudentNewStdID(String studentNewStdID) {
        return studentRepo.getImageByStudentNewStdID(studentNewStdID);
    }

    public Student uploadFileByStudentNewStdID(String studentNewStdID, MultipartFile file) {
        try {
            Optional<Student> studentOptional = studentRepo.getImageByStudentNewStdID(studentNewStdID);
            Student student;
            if (studentOptional.isPresent()) {
                student = studentOptional.get();
            } else {
                student = new Student();
                student.setStudentNewStdID(studentNewStdID);
            }
            student.setFileName(file.getOriginalFilename());
            student.setContentType(file.getContentType());
            student.setFileData(file.getBytes());

            return studentRepo.save(student);
        } catch (IOException e) {
            throw new RuntimeException("Failed to upload file", e);
        }
    }

    public Student getStudentDetailsByStudentNewStdID(String studentNewStdID) {
        Optional<Student> student = studentRepo.getImageByStudentNewStdID(studentNewStdID);
        return student.orElse(null); // Return null if student is not found
    }

    public List<Student> getStudentsByProgramAndIntake(String studentProgram, String studentIntake) {
        return studentRepo.findStudentsByProgramAndIntake(studentProgram, studentIntake);
    }

    public List<Map<String, String>> getStudentProgramAndIntake() {
        return studentRepo.findStudentProgramAndIntake();
    }

    public List<Map<String, Object>> getTotalIntakesByProgram() {
        return studentRepo.findTotalIntakesByProgram();
    }

    public Student handleStudentInsert(Student newStudent) {
        List<Student> studentsWithSameIC = studentRepo.findByStudentMalaysiaIC(newStudent.getStudentMalaysiaIC());

        if (studentsWithSameIC.isEmpty()) {
            // IC not found — generate new student ID
            newStudent.setStudentNewStdID(generateNewStudentID("ST"));
        } else {
            // IC found
            // Check if same program already exists
            boolean existsSameProgram = studentsWithSameIC.stream()
                    .anyMatch(s -> s.getStudentProgram().equalsIgnoreCase(newStudent.getStudentProgram()));

            if (existsSameProgram) {
                throw new RuntimeException("Student with same IC and Program already exists");
            }

            // Reuse existing student ID (from the first match)
            String existingID = studentsWithSameIC.get(0).getStudentNewStdID();
            newStudent.setStudentNewStdID(existingID);
        }

        return studentRepo.save(newStudent);
    }

    public Student deleteemployeeFileByUsername(String studentNewStdID) {
        Optional<Student> employeeOptional = studentRepo.findFirstByStudentNewStdID(studentNewStdID); // updated
        if (employeeOptional.isPresent()) {
            Student employee = employeeOptional.get();
            employee.setFileName(null);
            employee.setContentType(null);
            employee.setFileData(null);
            return studentRepo.save(employee);
        }
        return null;
    }
}
