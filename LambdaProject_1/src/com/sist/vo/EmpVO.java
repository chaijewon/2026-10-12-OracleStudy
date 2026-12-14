package com.sist.vo;
import java.util.*;

import lombok.Data;
// 캡슐화 => 데이터 은닉 => 데이터 보호 
@Data
public class EmpVO {
  private int empno,sal,comm,deptno;
  private String ename,job;
  private Date hiredate;
} 
