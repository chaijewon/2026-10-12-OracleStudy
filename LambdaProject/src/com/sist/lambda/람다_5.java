package com.sist.lambda;
import java.util.*;
import java.io.*;
/*
 *   1|
 *   꿈꾸던 어른이 되었나요?|
 *   머무르|꿈꾸던 어른이 되었나요?|
 *   //image.genie.co.kr/Y/IMAGE/IMG_ALBUM/087/778/042/87778042_1781747528347_1_140x140.JPG/dims/resize/Q_80,0
 */
class Music{
	private int no;
	private String title;
	private String singer;
	private String poster;
	public int getNo() {
		return no;
	}
	public void setNo(int no) {
		this.no = no;
	}
	public String getTitle() {
		return title;
	}
	public void setTitle(String title) {
		this.title = title;
	}
	public String getSinger() {
		return singer;
	}
	public void setSinger(String singer) {
		this.singer = singer;
	}
	public String getPoster() {
		return poster;
	}
	public void setPoster(String poster) {
		this.poster = poster;
	}
	
}
class MusicManager{
   public static List<Music> list=new ArrayList<Music>();
   static 
   {
	   try
	   {
		   FileReader fr=
				   new FileReader("c:\\oracleDev\\genie.txt");
		   String data="";
		   int i=0;
		   while((i=fr.read())!=-1)
		   {
			   data+=(char)i;
		   }
		   fr.close();
		   String[] datas=data.split("\n");
		   for(String m:datas)
		   {
			   StringTokenizer st=new StringTokenizer(m,"|");
			   Music mm=new Music();
			   mm.setNo(Integer.parseInt(st.nextToken()));
			   mm.setTitle(st.nextToken());
			   mm.setSinger(st.nextToken());
			   mm.setPoster(st.nextToken());
			   list.add(mm);
		   }
	   }catch(Exception ex) {}
   }
}
// 람다 => 가장 파일 읽기 / 외부에 크롤링 
// 데이터베이스는 SQL문장을 이용하는 것이 좋다 
public class 람다_5 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scan=new Scanner(System.in);
        MusicManager mm=new MusicManager();
        /*for(Music m:mm.list)
        {
        	System.out.println(m.getNo()+" "
        			+m.getTitle());
        }*/
        //mm.list.forEach(m->System.out.println(m.getNo()+"."+m.getTitle()));
        System.out.print("검색어:");
        String title=scan.next();
        /*
        for(Music m:mm.list)
        {
        	if(m.getTitle().contains(title))
        	{
        		System.out.println(m.getNo()+"."+m.getTitle());
        	}
        }*/
        mm.list.stream()
          .filter(m->m.getTitle().contains(title))
          .forEach(m->System.out.println(m.getNo()+"."+m.getTitle()));
        // for , if => 제어문을 쉽게 처리 => if(filter) 
        // for => forEach 
        // list안에 있는 모든 데이터를 읽기 => stream()
	}

}
