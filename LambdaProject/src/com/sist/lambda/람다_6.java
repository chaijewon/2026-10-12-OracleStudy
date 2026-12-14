package com.sist.lambda;

import java.util.ArrayList;

import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;

import java.util.*;
import java.io.*;
import java.net.*;
// https://www.kobis.or.kr/kobis/business/main/searchMainDailyBoxOffice.do
class Movie{
	private int rank;
	private String movieNm;
	private String watchGrade;
	private String genre;
	private String director;
	public int getRank() {
		return rank;
	}
	public void setRank(int rank) {
		this.rank = rank;
	}
	public String getMovieNm() {
		return movieNm;
	}
	public void setMovieNm(String movieNm) {
		this.movieNm = movieNm;
	}
	
	public String getWatchGrade() {
		return watchGrade;
	}
	public void setWatchGrade(String watchGrade) {
		this.watchGrade = watchGrade;
	}
	public String getGenre() {
		return genre;
	}
	public void setGenre(String genre) {
		this.genre = genre;
	}
	public String getDirector() {
		return director;
	}
	public void setDirector(String director) {
		this.director = director;
	}
	
}
class MovieManager{
   static List<Movie> list=new ArrayList<Movie>();
   static String strUrl="https://www.kobis.or.kr/kobis/business/main/searchMainDailyBoxOffice.do";
   static
   {
	   // 인스턴스는 사용할 수 없다 => static 변수 , 객체만 사용이 가능
	   /*
	    *    http://localhost:8080/web/movie/list.jsp
	    *    ----------------------------------------- URL
	    *                         -------------------- URI
	    */
	   try
	   {
		   URI uri=new URI(strUrl);
		   URL url=uri.toURL(); // url로 변경 
		   //URL u=new URL(strUrl); => 경고 
		   HttpURLConnection conn=(HttpURLConnection)url.openConnection();
		   // web에 연결 
		   String movie_data="";
		   if(conn!=null) // 연결 된 경우
		   {
			   // 데이터 읽기 
			   BufferedReader br=
					 new BufferedReader(
							 new InputStreamReader(
									 conn.getInputStream()));
			   while(true)
			   {
				   String line=br.readLine();
				   if(line==null) break;
				   //System.out.println(line);
				   movie_data+=line;
			   }
			   br.close();
		   }
		   // 데이터 분리 JSON => [{변수:값,변수:값...},{},{},{}]
		   // [] => ArrayList , Cursor 
		   // [{}] => 객체 , ROW
		   JSONParser jp=new JSONParser();
		   JSONArray root=(JSONArray)jp.parse(movie_data.trim());
		   for(int i=0;i<root.size();i++)
		   {
			   JSONObject obj=(JSONObject)root.get(i);
			   Movie m=new Movie();
			   m.setRank((int)((long)obj.get("rank")));
			   m.setMovieNm((String)obj.get("movieNm"));
			   m.setWatchGrade((String)obj.get("watchGradeNm"));
			   m.setGenre((String)obj.get("genre"));
			   m.setDirector((String)obj.get("director"));
			   list.add(m);
		   }
		   
	   }catch(Exception ex){ex.printStackTrace();}
   }
}
public class 람다_6 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        MovieManager mm=new MovieManager();
        /*for(Movie m:mm.list)
        {
        	System.out.println("순위:"+m.getRank());
        	System.out.println("영화명:"+m.getMovieNm());
        	System.out.println("등급:"+m.getWatchGrade());
        	System.out.println("장르:"+m.getGenre());
        	System.out.println("감독:"+m.getDirector());
        	System.out.println("========================");
        }*/
        mm.list.stream()
               .forEach(m->{
            	   System.out.println("순위:"+m.getRank());
               	   System.out.println("영화명:"+m.getMovieNm());
               	   System.out.println("등급:"+m.getWatchGrade());
               	   System.out.println("장르:"+m.getGenre());
               	   System.out.println("감독:"+m.getDirector());
               	   System.out.println("========================");
               });
        System.out.println("===== filter 사용 ======");
        mm.list.stream()
               .filter(m->m.getGenre().contains("애니메이션"))
               .forEach(m->{
            	   System.out.println("순위:"+m.getRank());
               	   System.out.println("영화명:"+m.getMovieNm());
               	   System.out.println("등급:"+m.getWatchGrade());
               	   System.out.println("장르:"+m.getGenre());
               	   System.out.println("감독:"+m.getDirector());
               	   System.out.println("========================");
               });
	}

}
