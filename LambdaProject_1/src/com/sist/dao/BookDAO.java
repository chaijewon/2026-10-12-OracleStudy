package com.sist.dao;
import java.util.*;
import java.sql.*;
import com.sist.vo.*;
public class BookDAO {
	   private Connection conn;
	   private PreparedStatement ps;
	   private final String URL="jdbc:oracle:thin:@localhost:1521:xe";
	   // 드라이버 등록 
	   // 웹 => DBCP , ORM (MyBatis) 
	   public BookDAO()
	   {
		   try
		   {
			   Class.forName("oracle.jdbc.driver.OracleDriver");
		   }catch(Exception ex)
		   {
			   ex.printStackTrace();
		   }
	   }
	   // 연결 
	   public void getConnection()
	   {
		   try
		   {
			   conn=DriverManager.getConnection(URL,"hr","happy");
		   }catch(Exception ex) {}
	   }
	   // 해제 
	   public void disConnection()
	   {
		   try
		   {
			   if(ps!=null) ps.close();
			   if(conn!=null) conn.close();
		   }catch(Exception ex) {}
	   }
	   
	   // customer 
	   public List<CustomerVO> customerAllData()
	   {
		   List<CustomerVO> list=new ArrayList<CustomerVO>();
		   try
		   {
			   getConnection();
			   String sql="SELECT custid,name,address,phone "
					     +"FROM customer";
			   ps=conn.prepareStatement(sql);
			   ResultSet rs=ps.executeQuery();
			   while(rs.next())
			   {
				   CustomerVO vo=
						   new CustomerVO();
				   vo.setCustid(rs.getInt(1));
				   vo.setName(rs.getString(2));
				   vo.setAddress(rs.getString(3));
				   vo.setPhone(rs.getString(4));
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
	   // book
	   public List<BookVO> bookAllData()
	   {
		   List<BookVO> list=new ArrayList<BookVO>();
		   try
		   {
			   getConnection();
			   String sql="SELECT bookid,bookname,publisher,price "
					     +"FROM book";
			   ps=conn.prepareStatement(sql);
			   ResultSet rs=ps.executeQuery();
			   while(rs.next())
			   {
				   BookVO vo=
						   new BookVO();
				   vo.setBookid(rs.getInt(1));
				   vo.setBookname(rs.getString(2));
				   vo.setPublisher(rs.getString(3));
				   vo.setPrice(rs.getInt(4));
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
	   // orders
	   public List<OrdersVO> ordersAllData()
	   {
		   List<OrdersVO> list=new ArrayList<OrdersVO>();
		   try
		   {
			   getConnection();
			   String sql="SELECT orderid,custid,bookid,saleprice,orderdate "
					     +"FROM orders";
			   ps=conn.prepareStatement(sql);
			   ResultSet rs=ps.executeQuery();
			   // vo , sql문장만 변경 => 라이브러리 (MyBatis , JPA)
			   while(rs.next())
			   {
				   OrdersVO vo=
						   new OrdersVO();
				   vo.setOrderid(rs.getInt(1));
				   vo.setCustid(rs.getInt(2));
				   vo.setBookid(rs.getInt(3));
				   vo.setSaleprice(rs.getInt(4));
				   vo.setOrderdate(rs.getDate(5));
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
}
