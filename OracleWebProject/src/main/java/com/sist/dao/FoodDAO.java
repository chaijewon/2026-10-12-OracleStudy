package com.sist.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.*;
import com.sist.vo.*;

public class FoodDAO {
	   private Connection conn;
	   private PreparedStatement ps;
	   private final String URL="jdbc:oracle:thin:@localhost:1521:XE";
	   private static FoodDAO dao;
	   // 클래스가 멤버 => null (메모리 주소가 없는 상태)
	   public FoodDAO()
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
	   public static FoodDAO getInstance()
	   {
		   if(dao==null)
			   dao=new FoodDAO();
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
	   // 기능 
	   // 1. 목록 
	   public List<FoodVO> foodListData(int page)
	   {
		   List<FoodVO> list=new ArrayList<FoodVO>();
		   try
		   {
			   getConnection();
			   // 페이지 나누는 방법 => 인라인뷰 
			   String sql="SELECT no,name,poster "
					     +"FROM food "
					     +"ORDER BY no ASC "
					     +"OFFSET ? ROWS FETCH NEXT 12 ROWS ONLY";
			   ps=conn.prepareStatement(sql);
			   final int ROWSIZE=12;
			   int start=(page-1)*ROWSIZE;
			   ps.setInt(1, start);
			   ResultSet rs=ps.executeQuery();
			   while(rs.next())
			   {
				   FoodVO vo=new FoodVO();
				   vo.setNo(rs.getInt(1));
				   vo.setName(rs.getString(2));
				   vo.setPoster(rs.getString(3));
				   list.add(vo);
			   }
			   rs.close();
		   }catch(Exception ex)
		   {
			   ex.printStackTrace();
		   }
		   finally
		   {
			   disConnection();
		   }
		   return list;
	   }
	   // 1-1 총페이지 
	   public int foodTotalPage()
	   {
		   int total=0;
		   try
		   {
			   getConnection();
			   String sql="SELECT CEIL(COUNT(*)/12) FROM food";
			   ps=conn.prepareStatement(sql);
			   ResultSet rs=ps.executeQuery();
			   rs.next();
			   total=rs.getInt(1);
			   rs.close();
		   }catch(Exception ex)
		   {
			   ex.printStackTrace();
		   }
		   finally
		   {
			   disConnection();
		   }
		   return total;
	   }
	   // 2. 상세보기 
}





