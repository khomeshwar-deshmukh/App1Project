package com.pack1;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;

@SuppressWarnings("serial")
@WebServlet("/fs")
public class firstServlet extends GenericServlet
{
  @Override
  	public void service(ServletRequest req, ServletResponse res) throws ServletException, IOException 
  	{
	  PrintWriter pw = res.getWriter();
	  res.setContentType("text/html");
	  
	  String user_name= req.getParameter("uname");
	  String user_mail= req.getParameter("umail");
	  String user_dob= req.getParameter("dob");
	  
	  //System.out.println("UserName : "+ user_name);
	  //System.out.println("UserMail : "+ user_mail);
	  //System.out.println("UserDOB : "+ user_dob);
	  
	  pw.print("<center><h1>");
	  pw.print("UserName : "+user_name+"<br><br>");
	  pw.print("UserMail : "+user_mail+"<br><br>");
	  pw.print("UserDOB : "+user_dob+"<br><br>");
	  pw.print("UserDOB : "+user_dob+"<br><br>");
	  pw.print("</center></h1>");
	  
  	}
}
