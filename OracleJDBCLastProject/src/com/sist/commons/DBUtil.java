package com.sist.commons;
import java.sql.*;
public class DBUtil {
   private Connection conn;
   private final String URL="jdbc:oracle:thin:@localhost:1521:XE";
   // 드라이버 등록 
   public DBUtil()
   {
	   try
	   {
		   Class.forName("oracle.jdbc.driver.OracleDriver");
		   // driver => 각 데이터베이스 업체에서 제공 
		   // => 통합 : mvnrepository.com 
	   }catch(Exception ex){
		   ex.printStackTrace();
	   }
   }
   // 설정 파일 => XML (Mybatis / Spring) 
   //                           | xml 소스 많다 => 설정을 자동으로 Boot
   // 연결 
   public Connection getConnection()
   {
	   try
	   {
		   conn=DriverManager.getConnection(URL,"hr","happy");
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
}



