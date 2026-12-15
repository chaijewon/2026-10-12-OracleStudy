package com.sist.vo;
/*
 *   데이터베이스 설계 
 *   화면 UI 
 *   VO 
 *   DAO 
 *   화면 출력 
 *      ID       NOT NULL VARCHAR2(20)  
		PWD      NOT NULL VARCHAR2(10)  
		NAME     NOT NULL VARCHAR2(51)  
		SEX               CHAR(6)       
		BIRTHDAY NOT NULL VARCHAR2(30)  
		EMAIL             VARCHAR2(50)  
		POST     NOT NULL VARCHAR2(7)   
		ADDR1    NOT NULL VARCHAR2(350) 
		ADDR2             VARCHAR2(100) 
		PHONE             VARCHAR2(13)  
		CONTENT  NOT NULL CLOB          
		ADMIN             CHAR(1)       
		REGDATE           DATE        
 */
import java.util.*;

import lombok.Data;
@Data
public class MemberVO {
  private String id,pwd,name,sex,birthday,email , post,
                 addr1,addr2,phone,content,admin;
  private Date regdate;
}
