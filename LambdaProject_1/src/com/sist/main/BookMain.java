package com.sist.main;
import java.util.*;
import java.util.stream.Collectors;

import com.sist.dao.*;
import com.sist.vo.*;
/*
 *   JOIN 
 *     Orders + Customer (INNER JOIN) 
 *     
 *     SELECT orderid,name 
 *     FROM orders 
 *     JOIN customer 
 *     ON orders.custid=customer.custid 
 *     
 *     =>  람다로 변경 
 */
public class BookMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        BookDAO dao=new BookDAO();
        List<CustomerVO> customers=dao.customerAllData();
        List<BookVO> books=dao.bookAllData();
        List<OrdersVO> orders=dao.ordersAllData();
        
        System.out.println("======== 고객 명단 ========");
        customers.stream()
                 .forEach(c->System.out.println(
                		c.getCustid()+" "
                		+c.getName()+" "
                		+c.getAddress()+" "
                		+c.getPhone()
                  ));
        System.out.println("======== 책 목록 ========");
        books.stream()
                 .forEach(b->System.out.println(
                		b.getBookid()+" "
                		+b.getBookname()+" "
                		+b.getPublisher()+" "
                		+b.getPrice()
                  ));
        System.out.println("======== 구매내역 =======");
        orders.stream()
                 .forEach(o->System.out.println(
                     o.getOrderid()+" "
                     +o.getCustid()+" "
                     +o.getBookid()+" "
                     +o.getSaleprice()+" "
                	 +o.getOrderdate().toString()
                  ));
        // => 파일 , 크롤링 
        System.out.println("========= Orders + Customer Join ======");
        orders.stream()
              .flatMap(o->
                 customers.stream()
                          .filter(c-> c.getCustid()==o.getCustid())
                          .map(c->o.getOrderid()+":"+c.getName())
              )
             .forEach(System.out::println);
				
		System.out.println("======== Orders + Book JOIN =======");
		  orders.stream()
		      .flatMap(o->
		        // stream을 모아서 => list를 통합 
		        books.stream()
		             .filter(b -> b.getBookid()==o.getBookid())
		             // 조인 조건 
		             .map(b->b.getBookid()+":"+b.getBookname()+":"
		            	 +o.getSaleprice()) // SELECT
		      )
		      .forEach(System.out::println);
		
		      System.out.println("=== Orders + Customer + Book ====");
		      /*
		       *    주문번호 / 고객명 / 도서명 / 판매 가격 
		       *    SELECT o.orderid ,
		       *           c.name,
		       *           b.bookname,
		       *           o.saleprice
		       *    FROM orders o
		       *    JOIN customer c 
		       *    ON o.custid=c.custid 
		       *    JOIN book b
		       *    ON o.bookid=b.bookid 
		       */
		      orders.stream()
	            .flatMap(o-> 
	               customers.stream()
	               .filter(c-> c.getCustid()==o.getCustid())
	               .flatMap(c-> 
	                  books.stream()
	                  .filter(b-> b.getBookid()==o.getBookid())
	                  .map(b-> 
	                     o.getOrderid() +" "
	                     +c.getName()+" "
	                     +b.getBookname()+" "
	                     +o.getSaleprice()
	                  )
	            	)
	            
	            )
	          .forEach(System.out::println);
		      /*
		       *    1. orders.stream() 
		       *       주문 데이터 추출 
		       *               |
		       *    2. customers.stream() 
		       *       고객 목록 검색 
		       *             |
		       *    3. filter 
		       *       고객번호 비교 => 조인 
		       *           |
		       *    4. books.stream()+filter
		       *       도서 번호 비교 
		       *           |
		       *    5. map() 
		       *       새로운 데이터 출력 
		       *       SELECT => 주문번호 , 도서명 , 고객명 , 판매가격
		       *           |
		       *    6. map 만든 데이터를 forEach를 이용해서 출력 
		       *       ---- 데이터 출력에 맞는 형태로 변환 
		       *       
		       *     flatMap(o->...) : 주문지준으로 고객검색  
		       *     flatMap(c->...) : 고객이 연결된 주문 도서 검색 
		       *     map => SELECT 역할 
		       *     
		       *     => SQL (조인) 
		       *          | => 처리가 어려운 부분 => 람다를 이용해서 처리
		       *                
		       */
		      System.out.println("====== JOIN + GROUP BY ======");
		      // 고객별 총 주문 금액 확인  
		      /*
		       *   SELECT c.name  , sum(o.saleprice)
		       *   FROM customer c
		       *   JOIN orders o 
		       *   ON c.custid=o.custid 
		       *   GROUO BY c.name;
		       *   
		       */
		      Map<Integer,Integer> result=
		    		  orders.stream()
		    		  .collect(Collectors.groupingBy(
		    			 o->o.getCustid(),
		    			 Collectors.summingInt(o->o.getSaleprice())
		    		  ));
		      result.forEach((custid,total)->{
		    	  customers.stream()
		    	  .filter(c->c.getCustid()==custid)
		    	  .forEach(c->System.out.println(c.getName()+":"+total)
		    	 );
		      });
		      // 파일 읽기 => 웹에서 데이터 읽기 => 조인이 어렵다 
		      // 보안에서 주로 사용 (JWT) => Spring Security 
		      // 람다 => 자바스크립트 
		      
	    }
	
	     /*
	      *   flatMap : 여러 Stream을 한개의 stream으로 변경  
	      *   filter : 조인 조건 
	      *   map : 결과 데이터를 반환 => 새로운 데이터를 생성 
	      */
	    // 주문번호 , 도서명 , 판매 가격 
	    /*
	     *    데이터베이스 => 람다보다 SQL문장으로 처리 
	     *    SELECT o.orderid,b.bookname,o.saleprice 
	     *    FROM orders o
	     *    JOIN book b
	     *    ON o.bookid = b.bookid 
	     */
	    
	 }


