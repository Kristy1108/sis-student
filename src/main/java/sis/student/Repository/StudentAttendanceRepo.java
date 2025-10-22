package sis.student.Repository;

import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import sis.student.Entity.StudentAttendance;

import java.util.List;

public interface StudentAttendanceRepo extends JpaRepository<StudentAttendance, Long> {

    List<StudentAttendance> findByStdAtdEnrollDateProgCodeAndStdAtdCourseAndStdAtdName(String stdAtdEnrollDateProgCode, String stdAtdCourse, String stdAtdName);

    List<StudentAttendance> findByStdAtdEnrollDateProgCodeAndStdAtdCourseAndStdAtdDate(String stdAtdEnrollDateProgCode, String stdAtdCourse, String stdAtdDate);

    List<StudentAttendance> findByStdAtdEnrollDateProgCodeAndStdAtdCourse(String stdAtdEnrollDateProgCode, String stdAtdCourse);

    @Modifying
    @Transactional
    @Query("DELETE FROM StudentAttendance s WHERE s.stdAtdEnrollDateProgCode = :stdAtdEnrollDateProgCode AND s.stdAtdCourse = :stdAtdCourse")
    void deleteByStdAtdEnrollDateProgCodeAndStdAtdCourse(@Param("stdAtdEnrollDateProgCode") String stdAtdEnrollDateProgCode, @Param("stdAtdCourse") String stdAtdCourse);

    @Query("SELECT s.id FROM StudentAttendance s WHERE s.stdAtdEnrollDateProgCode = :stdAtdEnrollDateProgCode AND s.stdAtdCourse = :stdAtdCourse AND s.stdAtdDate = :stdAtdDate")
    List<Long> findIdsByEnrollDateProgCodeAndCourseAndStdAtdDate(@Param("stdAtdEnrollDateProgCode") String stdAtdEnrollDateProgCode, @Param("stdAtdCourse") String stdAtdCourse, @Param("stdAtdDate") String stdAtdDate);

    @Modifying
    @Query("UPDATE StudentAttendance s SET s.stdAtdStatus = '', s.stdAtdName = '', s.stdAtdID = '' WHERE s.stdAtdEnrollDateProgCode = :stdAtdEnrollDateProgCode AND s.stdAtdCourse = :stdAtdCourse")
    void updateStatusToNull(@Param("stdAtdEnrollDateProgCode") String stdAtdEnrollDateProgCode, @Param("stdAtdCourse") String stdAtdCourse);

    @Modifying
    @Query("UPDATE StudentAttendance s SET s.stdAtdName = :stdAtdName, s.stdAtdID = :stdAtdID, s.stdAtdStatus = :stdAtdStatus WHERE s.id = :studentId")
    void updateStudentAttendanceFields(@Param("studentId") Long studentId, @Param("stdAtdName") String stdAtdName, @Param("stdAtdID") String stdAtdID, @Param("stdAtdStatus") String stdAtdStatus);

    @Query("SELECT s FROM StudentAttendance s WHERE s.stdAtdID LIKE %:stdAtdID%")
    List<StudentAttendance> findByStdAtdID(@Param("stdAtdID") String stdAtdID);

}

