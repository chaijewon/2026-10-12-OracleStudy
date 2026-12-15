package com.sist.commons;
import java.io.FileInputStream;
import java.io.InputStream;
import java.sql.*;
import java.util.Properties;
public class DBUtil_1 {
   private String driver,url,username,password;
   private Connection conn;
   
   public DBUtil_1()
   {
	   try
	   {
		   Properties prop=new Properties();
		   InputStream is=new FileInputStream("c:\\oracleDev\\db.properties");
		   if(is!=null)
		   {
			   prop.load(is);
			   is.close();
			   
			   driver=prop.getProperty("driver");
			   url=prop.getProperty("url");
			   username=prop.getProperty("username");
			   password=prop.getProperty("password");
		   }
		   
		   Class.forName(driver);
	   }catch(Exception ex) 
	   {
		   ex.printStackTrace();
	   }
   }
   public Connection getConnection()
   {
	   try
	   {
		   conn=DriverManager.getConnection(url,username,password);
	   }catch(Exception ex) {}
	   
	   return conn;
   }
   // 닫기 
   public void disConnection(Connection conn,PreparedStatement ps)
   {
	   try
	   {
		   if(ps!=null) ps.close();
		   if(conn!=null) conn.close();
	   }catch(Exception ex) {}
   }
   public static void main(String[] args) {
	  DBUtil_1 a=new DBUtil_1();
	  System.out.println(a.driver);
	  System.out.println(a.url);
	  System.out.println(a.username);
	  System.out.println(a.password);
   }
}
