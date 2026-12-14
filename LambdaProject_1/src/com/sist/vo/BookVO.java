package com.sist.vo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/*
 *   BOOKID    NOT NULL NUMBER(3)    
BOOKNAME           VARCHAR2(40) 
PUBLISHER          VARCHAR2(40) 
PRICE              NUMBER(8)

       오라클 
       문자형 
         CHAR 
         VARCHAR2
         CLOB  -------------------- String 
       숫자형 
         NUMBER 
         NUMBER(4)
         ----------------------------int 
         NUMBER(7,2)
         ----------------------------double 
       날짜형 
         DATE  
         --------------------- java.util.Date
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class BookVO {
  private int bookid,price;
  private String bookname,publisher;
}
