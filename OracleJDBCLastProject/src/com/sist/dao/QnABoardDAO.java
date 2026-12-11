package com.sist.dao;
import java.util.*;
import java.sql.*;
import com.sist.vo.*;
import com.sist.commons.*;
public class QnABoardDAO {
  private Connection conn;
  private PreparedStatement ps;
  private DBUtil db=new DBUtil();
  private static QnABoardDAO dao;
  
  public static QnABoardDAO getInstance()
  {
	  if(dao==null)
		  dao=new QnABoardDAO();
	  return dao;
  }
  // 목록 읽기 
  public List<QnABoardVO> qnaListData(int page)
  {
	  List<QnABoardVO> list=new ArrayList<QnABoardVO>();
	  try
	  {
		  conn=db.getConnection();
		  String sql="SELECT no,subject,name,regdate,hit,group_tab "
				    +"FROM qnaboard "
				    +"ORDER BY group_id DESC,group_step ASC "
				    +"OFFSET ? ROWS FETCH NEXT 10 ROWS ONLY";
		  ps=conn.prepareStatement(sql);
		  int start=(page*10)-10;
		  ps.setInt(1, start);
		  ResultSet rs=ps.executeQuery();
		  while(rs.next())
		  {
			  QnABoardVO vo=new QnABoardVO();
			  vo.setNo(rs.getInt(1));
			  vo.setSubject(rs.getString(2));
			  vo.setName(rs.getString(3));
			  vo.setRegdate(rs.getDate(4));
			  vo.setHit(rs.getInt(5));
			  vo.setGroup_tab(rs.getInt(6));
			  
			  list.add(vo);
		  }
		  rs.close();
	  }catch(Exception ex)
	  {
		  ex.printStackTrace();
	  }
	  finally
	  {
		  db.disConnection(conn, ps);
	  }
	  return list;
  }
  // 총페이지 => detail.jsp?no=<%=no%>
  /*
   *   SELECT =>검색 
   *   SELECT * | column_list
   *   FROM table_name|view_name|SELECT ~~
   *   [
   *      WHERE 
   *      GROUP BY 
   *      HAVING 
   *      ORDER BY
   *   ]
   *   
   *   내장 함수 
   *   --------
   *   숫자 : CEIL / MOD / ROUND 
   */
  public int qnaTotalPage()
  {
	  int total=0;
	  try
	  {
		  conn=db.getConnection();
		  String sql="SELECT CEIL(COUNT(*)/10) FROM qnaboard";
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
		  db.disConnection(conn, ps);
	  }
	  return total;
  }
  // 추가 INSERT => COMMIT  QnABoardVO=ROW
  public void qnaInsert(QnABoardVO vo)
  {
	  try
	  {
		  conn=db.getConnection();
		  String sql="INSERT INTO qnaboard(no,name,subject,content,pwd,group_id) "
				    +"VALUES(qna_no_seq.nextval,?,?,?,?,"
				    +"(SELECT NVL(MAX(group_id)+1,1) FROM qnaboard))";
		  ps=conn.prepareStatement(sql);
		  // ? 값을 채운다 
		  ps.setString(1, vo.getName());
		  ps.setString(2, vo.getSubject());
		  ps.setString(3, vo.getContent());
		  ps.setString(4, vo.getPwd());
		  
		  ps.executeUpdate();
	  }catch(Exception ex)
	  {
		  ex.printStackTrace();
	  }
	  finally
	  {
		  db.disConnection(conn, ps);
	  }
  }
  // 상세보기 
  public QnABoardVO qnaDetailData(int no)
  {
	  QnABoardVO vo=new QnABoardVO();
	  try
	  {
		  conn=db.getConnection();
		  String sql="UPDATE qnaboard SET "
				    +"hit=hit+1 "
				    +"WHERE no=?";
		  ps=conn.prepareStatement(sql);
		  ps.setInt(1, no);
		  ps.executeUpdate();
		  
		  
		  sql="SELECT no,name,subject,content,hit,regdate "
		     +"FROM qnaboard "
			 +"WHERE no=?";
		  ps=conn.prepareStatement(sql);
		  ps.setInt(1, no);
		  ResultSet rs=ps.executeQuery();
		  rs.next();
		  vo.setNo(rs.getInt(1));
		  vo.setName(rs.getString(2));
		  vo.setSubject(rs.getString(3));
		  vo.setContent(rs.getString(4));
		  vo.setHit(rs.getInt(5));
		  vo.setRegdate(rs.getDate(6));
		  rs.close();
	  }catch(Exception ex)
	  {
		  ex.printStackTrace();
	  }
	  finally
	  {
		  db.disConnection(conn, ps);
	  }
	  return vo;
  }
  // 답변 
  // 수정 
  // 삭제  ==> CRUD 
}
