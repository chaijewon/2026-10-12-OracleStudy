package com.sist.main;
import java.util.*;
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


