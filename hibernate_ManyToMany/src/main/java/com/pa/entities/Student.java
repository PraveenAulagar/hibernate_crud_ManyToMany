package com.pa.entities;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToMany;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

@Entity
@Table	
public class Student {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY, generator = "st_id")
	@SequenceGenerator(name = "st_id",sequenceName = "student_id",initialValue = 3001, allocationSize = 1)
	private int StdId;
	
	private String stdName;
	
	private LocalDate admDate;
	
	@ManyToMany(cascade = CascadeType.ALL)
	@JoinColumn
	private   List<Course> courses=new ArrayList<>();

	public int getStdId() {
		return StdId;
	}

	public void setStdId(int stdId) {
		StdId = stdId;
	}

	public String getStdName() {
		return stdName;
	}

	public void setStdName(String stdName) {
		this.stdName = stdName;
	}

	public LocalDate getAdmDate() {
		return admDate;
	}

	public void setAdmDate(LocalDate admDate) {
		this.admDate = admDate;
	}

	public List<Course> getCourses() {
		return courses;
	}

	public void setCourses(List<Course> courses) {
		this.courses = courses;
	}

	@Override
	public String toString() {
		return "Student [StdId=" + StdId + ", stdName=" + stdName + ", admDate=" + admDate + ", courses=" + courses
				+ "]";
	};
	
}
