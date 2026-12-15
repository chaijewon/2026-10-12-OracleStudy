package com.sist.main;
/*
 *   1. 람다식 
 *     = java 8부터 시작 
 *     = 익명의 함수를 간결하게 표현 
 *       --------- 생성자안에서 오버라이딩 
 *     = 불필요한 코드 생략 가능 
 *     = 함수형 인터페이스 기반으로 동작 
 *   2. 기본문법 
 *      (매개변수)->{실행문}
 *      
 *   예) public void print(String s) 
 *       {
 *          System.out.println(s);
 *       }
 *       
 *       s->System.out.println(s);
 *   3. 람다식 표현 방법 
 *      매개변수 1개 
 *      x->x*2
 *      매개변수 2개 
 *      (a,b)-> a+b
 *      실행문이 여러개 
 *      (a,b)-> {
 *         .....
 *         .....
 *         return a+b
 *       }
 *      매개변수 없는 경우 
 *      ()-> System.out.println("Hello");
 *      메소드 참조 
 *      System.out::println
 *   4. stream 주요 메소드 => 컬렉션을 중심으로 (List,Set,Map)
 *      list.stream() : 데이터를 읽어 온다 
 *      .filter(x->x>10) 조건 => if 
 *      .map(x->x*2) : 데이터 변경 
 *      .sorted() : 정렬 
 *      .limit(5) : 제한 
 *      .count() : 갯수 
 *      .forEach() : 반복 
 *      .collect() => List로 변환 *****
 *   5. JOIN / 집계 
 *   .fatMap() => 여러개의 stream을 연결 
 *   .groupingby() => GROUP BY
 *   .sumingInt() => 합 
 *   .counting() => COUNT 
 *   .average() => AVG 
 *   .max() / min() 
 *   
 *   6. SQL / Stream 
 *   SQL      Stream
 *   ----------------
 *   WHERE    filter()
 *   SELECT   map()
 *   JOIN     flatMap()+filter() 
 *   ORDER BY  sorted()
 *   DISTINCT  distinct() 
 *   GROUP BY groupingBy() 
 *   SUM      sumingInt() 
 *   count    count() / counting()
 *   
 *   ---------------------------------
 *   filter : 조건 검색 
 *   map  : 원하는 출력형태로 변환 
 *   flatMap : 여러개의 list연결 
 *   sorted : 정렬 
 *   forEach  : 반복 수행 
 *   collect : 결과값 수집 
 *   
 *   편리한게 어떤것인지 ....
 *   모든 프로그램은 결과값 도출 .... SQL / Java 
 *                               |     |
 *                               -------
 *                                 | 람다 스트림 
 *                                 
 *   SQL 
 *     SELECT / INSERT / UPDATE / DELETE 
 *              ------------------------- COMMIT 
 *     CREATE / ALTER / DROP / TRUNCATE / RENAME 
 *     GRANT / REVOKE 
 *     -----------------------------------------
 *     View / Sequence / Index 
 *     -----------------------------------------
 *     table => 데이터형 / 제약조건 
 *     -----------------------------------------
 *     SELECT : JOIN / Subquery 
 *     -----------------------------------------
 *     PL/SQL : Procedure / Trigger  
 *     
 *    자바 
 *      기본 : 변수 / 데이터형 / 연산자 / 제어문 / 배열 
 *      ---------------------------------------
 *      객체지향 : 클래스 , 객체 , 메소드 , 생성자 
 *      ---------------------------------------
 *       | 3대 특성 : 캡슐화 , 상속 , 다형성 
 *      ---------------------------------------
 *      클래스 종류 : 추상 클래스 , 인터페이스 
 *      ---------------------------------------
 *      예외처리 
 *      ---------------------------------------
 *      라이브러리 
 *        => 컬렉션 , IO , java.util / java.lang 
 *        -------------------------------------
 *      고급 
 *        => 리플렉션 / 어노테이션 / JSON 
 *      ---------------------------------------
 */
public class Lambda정리 {

}
