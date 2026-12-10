package com.sist.dao;
import java.util.*;
import java.sql.*;
import com.sist.vo.*;
import com.sist.commons.*;
public class MemberDAO {
   private Connection conn;
   private PreparedStatement ps;
   private DBUtil db=new DBUtil();
   private static MemberDAO dao;
   
   public static MemberDAO getInstance()
   {
	   if(dao==null)
		   dao=new MemberDAO();
	   return dao;
   }
   public int idCheck(String id)
   {
	   int count=0;
	   try
	   {
		   conn=db.getConnection();
		   String sql="SELECT COUNT(*) FROM member "
				     +"WHERE id=?";
		   ps=conn.prepareStatement(sql);
		   ps.setString(1, id);
		   ResultSet rs=ps.executeQuery();
		   rs.next();
		   count=rs.getInt(1);
		   rs.close();
	   }catch(Exception ex)
	   {
		   ex.printStackTrace();
	   }
	   finally
	   {
		   db.disConnection(conn, ps);
	   }
	   return count;
   }
}
