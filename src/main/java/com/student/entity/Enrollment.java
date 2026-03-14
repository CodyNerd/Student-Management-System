package com.student.entity;

import java.util.Objects;

public class Enrollment {
	private int id;
	private String grade;
	private int credit;
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getGrade() {
		return grade;
	}
	public void setGrade(String grade) {
		this.grade = grade;
	}
	public int getCredit() {
		return credit;
	}
	public void setCredit(int credit) {
		this.credit = credit;
	}
	@Override
	public int hashCode() {
		return Objects.hash(credit, grade, id);
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Enrollment other = (Enrollment) obj;
		return credit == other.credit && Objects.equals(grade, other.grade) && id == other.id;
	}
	@Override
	public String toString() {
		return "Enrollment [id=" + id + ", grade=" + grade + ", credit=" + credit + "]";
	}
	public Enrollment(int id, String grade, int credit) {
		super();
		this.id = id;
		this.grade = grade;
		this.credit = credit;
	}
	
	
}
