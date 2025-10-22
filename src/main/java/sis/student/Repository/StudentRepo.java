package sis.student.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import sis.student.Entity.Student;

import java.util.List;
import java.util.Map;
import java.util.Optional;

public interface StudentRepo extends JpaRepository<Student,Long> {

    @Query("SELECT t.studentNewStdID, t.studentPasswd, t.studentRole, t.studentName, t.id, t.studentMalaysiaIC, t.studentIntake, t.studentProgram  FROM Student t")
    List<Object[]> findStudentInfo();

    @Query("SELECT t.studentNewStdID, t.studentName, t.studentIntake  FROM Student t WHERE t.studentIntake = :studentIntake")
    List<Object[]> findInfoByStudentIntake(@Param("studentIntake") String studentIntake);

    List<Student> findByStudentNewStdID(String studentNewStdID);

    Optional<Student> findFirstByStudentNewStdID(String studentNewStdID);

    Optional<Student> getImageByStudentNewStdID(String studentNewStdID);

    @Query("SELECT t.studentNewStdID FROM Student t")
    List<String> findAllStudentNewIDs();

    @Query("SELECT t FROM Student t WHERE t.studentProgram = :studentProgram AND t.studentIntake = :studentIntake")
    List<Student> findStudentsByProgramAndIntake(@Param("studentProgram") String studentProgram, @Param("studentIntake") String studentIntake);

    @Query("SELECT DISTINCT t.studentProgram AS studentProgram, t.studentIntake AS studentIntake FROM Student t")
    List<Map<String, String>> findStudentProgramAndIntake();

    @Query("SELECT t.studentProgram AS studentProgram, COUNT(t) AS totalIntake FROM Student t GROUP BY t.studentProgram")
    List<Map<String, Object>> findTotalIntakesByProgram();

    List<Student> findByStudentMalaysiaIC(String studentMalaysiaIC);

}
