package sis.student.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import sis.student.Entity.StudentLeave;

import java.util.Optional;

public interface StudentLeaveRepo extends JpaRepository<StudentLeave, Integer> {

    Optional<StudentLeave> findByLeaveEnrollIDAndLeaveNameAndLeaveStartDay(String leaveEnrollID, String leaveName, String leaveStartDay);
}
