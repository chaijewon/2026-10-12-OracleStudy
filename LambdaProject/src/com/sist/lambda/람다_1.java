package com.sist.lambda;
/*
 *   람다식은 메소드를 하나의 간결한 표현식으로 작성하는 방법 
 *   JDK 1.8부터 등장 => 불필요한 코드를 줄이고 함수형 프로그램을 지원 
 *   람다식의 장점 
 *      코드가 간결하다 (O) / 함수형 프로그래밍 => C++ / GO 
 *        => 자바스크립트 (화살표함수 =>)
 *        function aaa(){
 *           처리 
 *        }
 *        
 *        let aaa=()=>처리 => Vue / React / Node
 *      유지보수 편리 
 *      컬렉션 처리에 유지 
 *   람다식의 단점 
 *      복잡한 코드 => 가독성이 떨어진다 
 *      디버깅이 어렵다 
 *      예외처리 불편 
 *      변수 제약 => 외부변수는 final
 *      
 *    int num=10;
 *    Runnable r=()->{
 *       num=20; ====> 오류 발생 
 *       System.out.println(num);
 *    }
 *    
 *    익명의 클래스 => 추상 클래스가 1개만 있어야 된다 
 *    Runnable r=new Runnable(){
 *      public void run(){
 *        
 *      }
 *    };
 *    
 *    사용법 
 *      () -> {} : 메소드명 생략 
 *                 이름이 없어서 익명 => 이름이 없는 미니 함수 
 *    1) 기본 문법 
 *       (매개변수) -> {실행문}
 *       (a,b) -> a+b 
 *       재사용보다는 => 즉석 사용시에 주로 사용 (간결)
 *       반복문 / List 처리 / 조건 필터링 
 *       
 *       예)  List<Integer> list=new ArrayList<Integer>();
 *           List<Integer> list=List.of(1,2,3,4,6,7,10,15,30...)
 *           for(int i=0;i<list.size();i++)
 *           {
 *               if(list.get(i)>10)
 *               {
 *                  System.out.println(list.get(i));
 *               }
 *           }
 *           
 *           list.stream()
 *             .fiter(x->x>10)
 *             .forEach(System.out::println)
 */
import java.util.*;
public class 람다_1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        List<Integer> list=
        		new ArrayList<Integer>(List.of(1,2,3,4,5,6,7,8,9,10));
        // 기존 
        for(int i:list)
        {
        	if(i%2==0)
        	{
        		System.out.print(i+" ");
        	}
        }
        System.out.println("\n==== 람다 이용 =======");
        list.stream()
            .filter(x->x%2==0) // if => 조건문 
            .forEach(System.out::println); // 메소드 참조 ::
        // (int a,int b)->a+b  (X)  => (a,b)->a+b
        /*
         *   람다식 
         *     => 익명의 함수 
         *     => 메소드 처리 , 매개변수 전달이 가능 
         *     => 코드가 간결하다 
         *     => 함수형 프로그래밍 
         *   규칙이 존재 
         *     => 매개변수안에 데이터형 생략 
         *     => 리턴형 {return a} => {a} 
         *   인터페이스로 제작 
         *       => 사용자 정의보다는 스트림을 주로 사용  
         *   사용 위치 
         *     => 메소드 => 한번만 사용한다 (재사용이 없다) 
         *        | 내용이 긴 경우에는 람다식을 사용하지 않는다 
         *     
         */
	}

}
