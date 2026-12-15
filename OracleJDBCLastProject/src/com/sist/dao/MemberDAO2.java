package com.sist.dao;
import java.util.*;

import org.apache.ibatis.io.Resources;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;
import org.apache.ibatis.session.SqlSessionFactoryBuilder;

import com.sist.vo.MemberVO;

import java.io.*;
public class MemberDAO2 {
   private static SqlSessionFactory ssf;
   private static MemberDAO2 dao;
   static
   {
	   try
	   {
		   Reader reader=Resources.getResourceAsReader("Config.xml");
		   ssf=new SqlSessionFactoryBuilder().build(reader);
	   }catch(Exception ex){
		   ex.printStackTrace();
	   }
   }
   public static MemberDAO2 getInstance()
   {
	   if(dao==null)
		   dao=new MemberDAO2();
	   return dao;
   }
   /*
    *  <insert id="memberInsert" parameterType="MemberVO">
	    INSERT INTO member VALUES(
	      #{id}, 
	      #{pwd},
	      #{name},
	      #{sex},
	      #{birthday},
	      #{email},
	      #{post},
	      #{addr1},
	      #{addr2},
	      #{phone},
	      #{content},
	      'n',
	      SYSDATE
	    )
	  </insert>
    */
   public void memberInsert(MemberVO vo)
   {
	   SqlSession session=ssf.openSession(true);
	   session.insert("memberInsert",vo);
	   session.close();
   }
   /*
    *   <select id="memberIdCount" parameterType="string" resultType="int">
		    SELECT COUNT(*) FROM member 
		    WHERE id=#{id}
		  </select>
    */
   public int memberIdCount(String id)
   {
	   SqlSession session=ssf.openSession();
	   int count=session.selectOne("memberIdCount",id);
	   session.close();
	   return count;
   }
   /*
    *   <select id="memberGetPassword" parameterType="string" resultType="string">
		    SELECT pwd FROM member
		    WHERE id=#{id}
		  </select>
    */
   public String memberGetPassword(String id)
   {
	   SqlSession session=ssf.openSession();
	   String pwd=session.selectOne("memberGetPassword",id);
	   session.close();
	   return pwd;
   }
}
