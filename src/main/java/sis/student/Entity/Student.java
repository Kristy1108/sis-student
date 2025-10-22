package sis.student.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@Table(name = "Student")
@NoArgsConstructor
@AllArgsConstructor
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    //Student Info

    @Column(name = "studentNewStdID")
    private String studentNewStdID;

    @Column(name = "studentTotalPoints")
    private String studentTotalPoints;

    @Column(name = "studentProgram")
    private String studentProgram;

    @Column(name = "studentIntake")
    private String studentIntake;

    @Column(name = "studentSalesPerson")
    private String studentSalesPerson;

    @Column(name = "studentNotes")
    private String studentNotes;

    @Column(name = "studentCompleted")
    private String studentCompleted;

    @Column(name = "studentClassMethod")
    private String studentClassMethod;

    @Column(name = "studentCoursePackages")
    private String studentCoursePackages;

    @Column(name = "studentDisease")
    private String studentDisease;

    @Column(name = "studentName")
    private String studentName;

    @Column(name = "studentMalaysiaIC")
    private String studentMalaysiaIC;

    @Column(name = "studentOldStdID")
    private String studentOldStdID;

    @Column(name = "studentMobile1")
    private String studentMobile1;

    @Column(name = "studentMobile2")
    private String studentMobile2;

    @Column(name = "studentEmail1")
    private String studentEmail1;

    @Column(name = "studentEmail2")
    private String studentEmail2;

    @Column(name = "studentBirthDate")
    private String studentBirthDate;

    @Column(name = "studentAge")
    private String studentAge;

    @Column(name = "studentNationality")
    private String studentNationality;

    @Column(name = "studentAdress")
    private String studentAdress;

    @Column(name = "studentRole")
    private String studentRole;

    @Column(name = "studentPasswd")
    private String studentPasswd;

    @Column(name = "studentStatus")
    private String studentStatus;

    @Column(name = "loginStatus")
    private String loginStatus;

    @Column(name = "studentEnrollDate")
    private String studentEnrollDate;

    //Parent or Guardian Info

    @Column(name = "studentPrtName1")
    private String studentPrtName1;

    @Column(name = "studentPrtName2")
    private String studentPrtName2;

    @Column(name = "studentPrtIC1")
    private String studentPrtIC1;

    @Column(name = "studentPrtIC2")
    private String studentPrtIC2;

    @Column(name = "studentPrtMobile1")
    private String studentPrtMobile1;

    @Column(name = "studentPrtMobile2")
    private String studentPrtMobile2;

    @Column(name = "studentPrtMobile3")
    private String studentPrtMobile3;

    @Column(name = "studentPrtMobile4")
    private String studentPrtMobile4;

    @Column(name = "studentPrtEmail1")
    private String studentPrtEmail1;

    @Column(name = "studentPrtEmail2")
    private String studentPrtEmail2;

    //SPM Education

    @Column(name = "spmSubject")
    private String spmSubject;

    @Column(name = "spmGrade")
    private String spmGrade;

    @Column(name = "fileName")
    private String fileName;

    @Column(name = "contentType")
    private String contentType;

    @Lob
    @Column(name = "fileData", columnDefinition = "longblob")
    private byte[] fileData;

}