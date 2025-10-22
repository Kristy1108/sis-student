package sis.student.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@Table(name = "StudentLeave")
@AllArgsConstructor
@NoArgsConstructor
public class StudentLeave {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name = "leaveIntake")
    private String leaveIntake;

    @Column(name = "leaveCourse")
    private String leaveCourse;

    @Column(name = "leaveName")
    private String leaveName;

    @Column(name = "leaveNoOfDay")
    private String leaveNoOfDay;

    @Column(name = "leaveStartDay")
    private String leaveStartDay;

    @Column(name = "leaveEndDay")
    private String leaveEndDay;

    @Column(name = "leaveTypeOfLeave")
    private String leaveTypeOfLeave;

    @Column(name = "leaveReasonForLeave")
    private String leaveReasonForLeave;

    @Column(name = "leaveEnrollID")
    private String leaveEnrollID;

    //Attached Reason of Leave Document Information

    @Column(name = "fileName")
    private String fileName;

    @Column(name = "contentType")
    private String contentType;

    @Lob
    @Column(name = "fileData", columnDefinition = "longblob")
    private byte[] fileData;
}
