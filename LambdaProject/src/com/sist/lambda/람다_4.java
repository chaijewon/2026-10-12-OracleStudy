package com.sist.lambda;
import java.util.function.*;
public class 람다_4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        // Consumer => 매개변수로 값 전달 
		Consumer<String> c=s->System.out.println(s);
		c.accept("Java Lambda");
		
		// Supplier : 값을 변환 
		Supplier<Integer> s=()->100;
		System.out.println(s.get());
		
		// 값 변환 
		Function<Integer, Integer> f=n->n*2;
		System.out.println(f.apply(10));
		
		// 조건 검사 
		Predicate<Integer> p=n->n>=60;
		System.out.println(p.test(80));
	}
	// 컬렉션에서 주로 사용 
	/*
	 *    컬렉션    List,Set,Map  forEach 
	 *    데이터 검색  특정조거닝 맞는 경우 filter
	 *    데이터 변환  데이터 가공        map 
	 *    정렬       이름 / 가격...    sorted
	 *    집계      함 , 평균 , 갯수   reduce / count 
	 *    그룹      그룹 처리          groupingby
	 *    데이터베이스 조회ㅏ, 결과 출력   Stream 
	 *    웹 개발   이벤트 / 콜백처리   Consumer 
	 *    ---------------------- SQL + 람다 
	 *                 일반 자바개발자 => SQL을 선호    
	 */

}
