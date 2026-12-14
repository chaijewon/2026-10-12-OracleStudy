package com.sist.vo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/*
 *   CUSTID  NOT NULL NUMBER(3)    
NAME             VARCHAR2(40) 
ADDRESS          VARCHAR2(50) 
PHONE            VARCHAR2(20)
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class CustomerVO {
  private int custid;
  private String name,address,phone;
}
