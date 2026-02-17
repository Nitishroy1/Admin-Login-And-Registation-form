package com.pack1;

import java.io.Serializable;

public class AdminBean implements Serializable{
	private String a_name;
	private String a_pass;
	private String a_fname;
	private String a_lname;
	private String a_mail;
	private String a_phon;
	public String getA_name() {
		return a_name;
	}
	public void setA_name(String a_name) {
		this.a_name = a_name;
	}
	public String getA_pass() {
		return a_pass;
	}
	public void setA_pass(String a_pass) {
		this.a_pass = a_pass;
	}
	public String getA_fname() {
		return a_fname;
	}
	public void setA_fname(String a_fname) {
		this.a_fname = a_fname;
	}
	public String getA_lname() {
		return a_lname;
	}
	public void setA_lname(String a_lname) {
		this.a_lname = a_lname;
	}
	public String getA_mail() {
		return a_mail;
	}
	public void setA_mail(String a_mail) {
		this.a_mail = a_mail;
	}
	public String getA_phon() {
		return a_phon;
	}
	public void setA_phon(String a_phon) {
		this.a_phon = a_phon;
	}
	
	public AdminBean() {
		
	}

}
