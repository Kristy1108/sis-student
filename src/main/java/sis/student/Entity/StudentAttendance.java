package sis.student.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@Table(name = "StudentAttendance")
@NoArgsConstructor
@AllArgsConstructor
public class StudentAttendance {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(name = "stdAtdEnrollDateProgCode")
    private String stdAtdEnrollDateProgCode;

    @Column(name = "stdAtdCourse")
    private String stdAtdCourse;

    @Column(name = "stdAtdDate")
    private String stdAtdDate;

    @Column(name = "stdAtdSemester")
    private String stdAtdSemester;

    @Column(name = "stdAtdName", length = 1000)
    private String stdAtdName;

    @Column(name = "stdAtdID", length = 1000)
    private String stdAtdID;

    @Column(name = "stdAtdStatus", columnDefinition = "TEXT")
    private String stdAtdStatus;

    @Column(name = "stdAtdCourseName")
    private String stdAtdCourseName;
}
