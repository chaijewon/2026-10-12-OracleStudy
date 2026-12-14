package com.sist.vo;
/*
 *   ORDERID   NOT NULL NUMBER(3) 
CUSTID             NUMBER(3) 
BOOKID             NUMBER(3) 
SALEPRICE          NUMBER(8) 
ORDERDATE          DATE     
 */

import java.util.Date;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@Data // getter / setter 포함
@AllArgsConstructor // 매개변수가 있는 생성자 
@NoArgsConstructor // 매개변수가 없는 생성자
public class OrdersVO {
  private int orderid,custid,bookid,saleprice;
  private Date orderdate;
}
