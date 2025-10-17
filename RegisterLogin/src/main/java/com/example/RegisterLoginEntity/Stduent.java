package com.example.RegisterLoginEntity;

import jakarta.persistence.Entity;

/**
 * 
 */
@Entity

@table(name="stduent")
public class Stduent {

	

	@Id
	@Column(name="student_id",lenghth = 45)
	@GeneratedValue = GenerationType.AUTO)
    private int studentid;
	
    @Column(name="student_name",lenghth = 225)
    private int studentname;
    

    @Column(name="email",lenghth = 225)
    private int email;
    

    @Column(name="password",lenghth = 225)
    private int password;


public Stduent(int studentid, String studentname, String email,String password) {
	this.studentid = studentid;
	this.studentname =  studentname;
	this.email = email;
	this.password =  password;
	
	
}

public Stduent() {
	
	
}

public int getStudentid() {
	return studentid;
}

public void setStudentid(int studentid) {
	this.studentid = studentid;
}

public int getStudentname() {
	return studentname;
}

public void setStudentname(int studentname) {
	this.studentname = studentname;
}

public int getEmail() {
	return email;
}

public void setEmail(int email) {
	this.email = email;
}

public int getPassword() {
	return password;
}

public void setPassword(int password) {
	this.password = password;
}

@Override
public String toString() {
	return "Stduent [studentid=" + studentid + ", studentname=" + studentname + ", email=" + email + ", password="
			+ password + "]";
}

}















