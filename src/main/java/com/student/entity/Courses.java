package com.student.entity;

import java.util.Objects;

public class Courses {
	private int id;
	private String cname;
	private double fees;
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getCname() {
		return cname;
	}
	public void setCname(String cname) {
		this.cname = cname;
	}
	public double getFees() {
		return fees;
	}
	public void setFees(double fees) {
		this.fees = fees;
	}
	@Override
	public int hashCode() {
		return Objects.hash(cname, fees, id);
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Courses other = (Courses) obj;
		return Objects.equals(cname, other.cname)
				&& Double.doubleToLongBits(fees) == Double.doubleToLongBits(other.fees) && id == other.id;
	}
	@Override
	public String toString() {
		return "Courses [id=" + id + ", cname=" + cname + ", fees=" + fees + "]";
	}
	public Courses(int id, String cname, double fees) {
		super();
		this.id = id;
		this.cname = cname;
		this.fees = fees;
	}
	
	
}
