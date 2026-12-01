package com.sist.dao;
import java.util.*;
import java.sql.*;
public class BoardDAO {
   private Connection conn;//오라클 연결 => Socket
   private PreparedStatement ps; //송수신 (SQL전송 => 결과값 받는)
   // BufferedReader / OutputStream 
   private final String URL="jdbc:oracle:thin:@localhost:1521:XE";
   // 싱글턴 
   private static BoardDAO dao;
   
   // 1. 드라이버 등록 
   public BoardDAO()
   {
	   try
	   {
		   Class.forName("oracle.jdbc.driver.OracleDriver");
	   }catch(Exception ex)
	   {
		   ex.printStackTrace();
	   }
   }
   // 2. 싱글턴 => 접속자 한명당 1개만 사용이 가능 => 메모리 절약 (메모리 누수)
   public static BoardDAO getIntance()
   {
	   if(dao==null)
		   dao=new BoardDAO();
	   return dao;
   }
   // 3. 연결 
   public void getConnection()
   {
	   try
	   {
		   conn=DriverManager.getConnection(URL,"hr","happy");
	   }catch(Exception ex) {}
   }
   // 4. 닫기
   public void disConnection()
   {
	   try
	   {
		   if(ps!=null) ps.close();
		   if(conn!=null) conn.close();
	   }catch(Exception ex) {}
   }
   /// DAO의 필수 => MyBatis / JPA는 자동으로 추가 
   // 5. 기능 
   // 5-1 목록 출력 ==> 페이지 나누기 => OFFSET => SELECT
   /*
    *   BoardVO 
    *   => 게시물 한개 정보 : 상세보기 , 추가 수정 
    *   List<BoardVO>
    *   => 여러개 게시물 => 목록 / 검색  
    *   
    *      윈도우 / 웹 / 모바일
    *             ---------- JSON 
    *        |    |
    *        ------
    *         | DAO / VO는 변경이 없다 
    *      컬렉션 => 데이터를 모아서 전송 
    */
   public List<BoardVO> boardList(int page)
   {
	   List<BoardVO> list=new ArrayList<BoardVO>();
	   try
	   {
		   // 1. 연결 
		   getConnection();
		   // 2. SQL문장 
		   String sql="SELECT no,subject,name,regdate,hit "
				     +"FROM board "
				     +"ORDER BY no DESC "
				     +"OFFSET ? ROWS FETCH NEXT 10 ROWS ONLY";
		   // OFFSET은 0번 부터 => MySQL LIMIT ?,10
		   // 3. 오라클로 전송 
		   ps=conn.prepareStatement(sql);
		   // 4. ?에 값을 채운다 
		   int start=(page*10)-10;
		   // 1(0) 2(10) 3(20)...
		   ps.setInt(1, start);
		   // 5. SQL문장 실행을 요청 => 결과값 읽기 
		   ResultSet rs=ps.executeQuery();
		   while(rs.next())
		   {
			   // VO에 값을 채운다 => ROW와 매칭 
			   BoardVO vo=new BoardVO();
			   vo.setNo(rs.getInt(1));
			   vo.setSubject(rs.getString(2));
			   vo.setName(rs.getString(3));
			   vo.setRegdate(rs.getDate(4));
			   vo.setHit(rs.getInt(5));
			   /// 한개의 게시물 포함 
			   list.add(vo); 
			   /// 10개의 게시물을 묶는다 
		   }
		   rs.close();
	   }catch(Exception ex)
	   {
		   // 에러 메세지 확인
		   ex.printStackTrace();
	   }
	   finally
	   {
		   // 닫기
		   disConnection();
	   }
	   return list;
   }
   // 5-1-1
   public int boardTotalPage()
   {
	   int total=0;
	   try
	   {
		   // 1. 연결 
		   getConnection();
		   // 2. SQL문장 
		   String sql="SELECT CEIL(COUNT(*)/10) FROM board";
		   // 3. 오라클 전송 
		   ps=conn.prepareStatement(sql);
		   // 4. 실행후에 결과값을 메모리에 저장 
		   ResultSet rs=ps.executeQuery();
		   // 5. 실행된 데이터 첫번째에 커서 이동 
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
   // 5-2 추가 ==> INSERT  BoardVO: 게시물 1개
   // 리턴형 / 매개변수 
   public void boardInsert(BoardVO vo)
   {
	   try
	   {
		   
	   }catch(Exception ex)
	   {
		   ex.printStackTrace();
	   }
	   finally
	   {
		   disConnection();
	   }
   }
   // 5-3 상세보기 ==> WHERE => VO , no
   // 5-4 수정 ==> UPDATE => (VO , no)
   // 5-5 삭제 ==> DELETE => no
   
}
