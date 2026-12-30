package com.cts.entity;

import javax.persistence.Column;
import javax.persistence.DiscriminatorValue;
import javax.persistence.Entity;
import javax.persistence.Table;

@Entity
@Table(name="student_tableperclass")
// @DiscriminatorValue(value="student_type")
public class Student extends Person {

    @Column(name = "school_name", length = 50)
    private String schoolName;

    @Column(name = "fee", precision = 7, scale = 2)
    private float fee;

    @Column(name = "section_name", length = 30)
    private String sectionName;

    public Student() {

    }

    public Student(String name, String gender, String schoolName, float fee, String sectionName) {
        super();
        setName(name);
        setGender(gender);
        this.schoolName = schoolName;
        this.fee = fee;
        this.sectionName = sectionName;
    }

    public String getSchoolName() {
        return schoolName;
    }

    public void setSchoolName(String schoolName) {
        this.schoolName = schoolName;
    }

    public float getFee() {
        return fee;
    }

    public void setFee(float fee) {
        this.fee = fee;
    }

    public String getSectionName() {
        return sectionName;
    }

    public void setSectionName(String sectionName) {
        this.sectionName = sectionName;
    }

}