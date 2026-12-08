<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" import="java.util.*,com.sist.dao.*,com.sist.vo.*"%>
<%
    // 화면 출력 : HTML => 값은 자바에서 처리 
    // 화면 디자인 : CSS => 라이브러리 
    // 브라우저 자체 처리 : JavaScript => 라이브러리  Jquery / VueJS / React
    // 자바 코딩 => HTML 
    String strPage=request.getParameter("page");
    if(strPage==null)
    	strPage="1";
    int curpage=Integer.parseInt(strPage);
    int totalpage=0;
    
    // 목록 읽기 
    FoodDAO dao=FoodDAO.getInstance();
    List<FoodVO> list=dao.foodListData(curpage);
    totalpage=dao.foodTotalPage();
%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<link rel="stylesheet" href="https://maxcdn.bootstrapcdn.com/bootstrap/3.4.1/css/bootstrap.min.css">
<style type="text/css">
.container{
  margin-top: 50px;
}
.row {
  margin: 0px auto;
  width: 960px;
}
p {
   overflow: hidden;
   white-space: nowrap;
   text-overflow: ellipsis;
}
</style>
</head>
<body>
  <div class="container">
    <div class="row">
    <%
       for(FoodVO vo:list)
       {
    %>
     <div class="col-md-3">
	    <div class="thumbnail">
	      <a href="#">
	        <img src="<%= "http://menupan.com"+vo.getPoster()%>" alt="Lights" style="width:240px;height: 200px">
	        <div class="caption">
	          <p><%= vo.getName() %></p>
	        </div>
	      </a>
	    </div>
	  </div>
	<%
       }
	%>
    </div>
    <div class="row text-center" style="height: 20px">
        <a href="#" class="btn btn-sm btn-primary">이전</a>
        <%=curpage %> page / <%=totalpage %> pages
        <a href="#" class="btn btn-sm btn-primary">다음</a>
    </div>
  </div>
</body>
</html>


