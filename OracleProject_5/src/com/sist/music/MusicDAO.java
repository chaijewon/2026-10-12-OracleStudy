package com.sist.music;
import java.util.*;
import java.sql.*;
public class MusicDAO {
   private Connection conn;
   private PreparedStatement ps;
   private final String URL="jdbc:oracle:thin:@localhost:1521:XE";
   private static MusicDAO dao;
   // 클래스가 멤버 => null (메모리 주소가 없는 상태)
   public MusicDAO()
   {
	   try
	   {
		   Class.forName("oracle.jdbc.driver.OracleDriver");
		   //             com.mysql.cj.Driver
		   // ojdbc11.jar => Driver : 데이터베이스 업체 
		   // mvnrepository.com 
	   }catch(Exception ex)
	   {
		   ex.printStackTrace();
	   }
   }
   // 싱글턴 = 한개의 메모리 사용 : 서버연결 / 데이터베이스 연결 
   public static MusicDAO getInstance()
   {
	   if(dao==null)
		   dao=new MusicDAO();
	   return dao;
   }
   // 연결 
   public void getConnection()
   {
	   try
	   {
		   conn=DriverManager.getConnection(URL,"hr","happy");
		   // conn hr/happy
	   }catch(Exception ex) {}
   }
   // 닫기 
   public void disConnection()
   {
	   try
	   {
		  if(ps!=null) ps.close();
		  if(conn!=null) conn.close();
		  // exit
	   }catch(Exception ex) {}
   }
   // 추가 
   /*
    *   MNO           NUMBER         
		CNO           NUMBER         
		TITLE         VARCHAR2(2500) 
		SINGER        VARCHAR2(2000) 
		ALBUM         VARCHAR2(2000) 
		POSTER        VARCHAR2(300)  
		STATE         VARCHAR2(10)   
		IDCREMMENT    NUMBER         
		KEY           VARCHAR2(50)  
    */
   public void genieInsert(MusicVO vo)
   {
	   try
	   {
		   // 1. 연결 
		   getConnection();
		   // 2. SQL문장 만들기 
		   String sql="INSERT INTO genie_music VALUES("
				     +"(SELECT NVL(MAX(mno)+1,1) FROM genie_music),"
				     +"?,?,?,?,?,?,?,'')";
		   // 3. 전송 
		   ps=conn.prepareStatement(sql);
		   // 4. ?에 값을 채운다 
		   ps.setInt(1, vo.getCno());
		   ps.setString(2, vo.getTitle()); // ''
		   ps.setString(3, vo.getSinger());
		   ps.setString(4, vo.getAlbum());
		   ps.setString(5, vo.getPoster());
		   ps.setString(6, vo.getState());
		   ps.setInt(7, vo.getIdcrement());
		   // 5. 실행 요청 
		   ps.executeUpdate(); // 데이터 갱신 INSERT , UPDATE, DELETE 
		   // 데이터 읽기 executeQuery() : SELECT 
	   }catch(Exception ex)
	   {
		   ex.printStackTrace();
	   }
	   finally
	   {
		   disConnection();
	   }
   }
}
