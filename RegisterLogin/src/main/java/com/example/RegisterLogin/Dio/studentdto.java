package com.example.RegisterLogin.Dio;

public class studentdto {

   
	


	private int studentid;
 
    private int studentname;
   
    private int email;
   
    private int password;
    
    
    private studentdto(int studentid, String studentname, String email, String password) {
		super();
		this.studentid = studentid;
		this.studentname = studentname;
		this.email = email;
		this.password = password;
	}
    
    
    
    
    public studentdto() {
	         
    	
    	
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
		return "studentdto [studentid=" + studentid + ", studentname=" + studentname + ", email=" + email
				+ ", password=" + password + "]";
	}
    
    
    
	
	
    
    
    
    
    
}
