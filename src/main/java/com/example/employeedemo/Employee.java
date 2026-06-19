package com.example.employeedemo;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import java.time.LocalDate;
@Entity

public class Employee {

	@Id

	private int empId;

	private String empName;

	private String dept;

	private double sal;

	private LocalDate jDate;

	public void setId(int empId) {

		this.empId = empId;

	}

	public void setName(String empName) {

		this.empName = empName;

	}

	

	public void setDept(String dept) {

		this.dept = dept;

	}

	public void setSalary(double sal) {

		this.sal = sal;

	}

	public void setDate(LocalDate jDate) {

		this.jDate = jDate;

	}

	

	public int getId() {

		return empId;

	}

	

	public String getName() {

		return empName;

	}

	

	public String getDept() {

		return dept;

	}

	

	public double getSalary() {

		return sal;

	}

	

	public LocalDate getDate() {

		return jDate;

	}

	



}