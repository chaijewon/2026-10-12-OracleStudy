package com.sist.dao;
import java.util.*;
import java.sql.*;
import com.sist.vo.*;

import oracle.jdbc.OracleTypes;
public class CustomerDAO {
  private Connection conn;
  private CallableStatement cs;// Procedure호출 
  private final String URL="jdbc:oracle:thin:@localhost:1521:XE";
  // 드라이버 등록 
  public CustomerDAO()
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
  public void getConnection()
  {
	   try
	   {
		   conn=DriverManager.getConnection(URL,"hr","happy");
	   }catch(Exception ex) {}
	   
  }
  // 닫기 
  public void disConnection()
  {
	   try
	   {
		   if(cs!=null) cs.close();
		   if(conn!=null) conn.close();
	   }catch(Exception ex) {}
  }
  
  public List<CustomerVO> customerAllData(int page)
  {
	  List<CustomerVO> list=
			  new ArrayList<CustomerVO>();
	  try
	  {
		  getConnection();
		  String sql="{CALL customerSelect(?,?,?)}";
		  cs=conn.prepareCall(sql);
		  // ?에 값을 채운다 
		  int start=(page*10)-10;
		  cs.setInt(1, start);
		  cs.registerOutParameter(2, OracleTypes.CURSOR);
		  cs.registerOutParameter(3, OracleTypes.INTEGER);
		  // 실행 
		  cs.executeQuery();
		  // UPDATE , INSERT , DELETE => cs.executeQuery()
		  ResultSet rs=(ResultSet)cs.getObject(2);
		  int totalpage=cs.getInt(3);
		  
		  while(rs.next())
		  {
			  CustomerVO vo=new CustomerVO();
			  vo.setCustid(rs.getInt(1));
			  vo.setTotalpage(totalpage);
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
  /*
   *   CREATE OR REPLACE PROCEDURE customerFind(
		  pFd VARCHAR2,
		  pResult OUT SYS_REFCURSOR
		)
		IS
		BEGIN
		  OPEN pResult FOR
		    SELECT custid,name,address,phone
		    FROM customer 
		    WHERE name LIKE '%'||pFd||'%';
		END;
		/
   */
  public List<CustomerVO> customerFind(String fd)
  {
	  List<CustomerVO> list=
			  new ArrayList<CustomerVO>();
	  try
	  {
		  getConnection();
		  String sql="{CALL customerFind(?,?)}";
		  cs=conn.prepareCall(sql);
		  cs.setString(1, fd);
		  cs.registerOutParameter(2, OracleTypes.CURSOR);
		  
		  cs.executeQuery();
		  
		  // 결과값 받기 
		  ResultSet rs=(ResultSet)cs.getObject(2);
		  while(rs.next())
		  {
			  CustomerVO vo=new CustomerVO();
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
}
