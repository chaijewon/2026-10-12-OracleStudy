package com.sist.lambda;
// 인터페이스 => 추상메소드는 반드시 1개 / 재사용시에는 default 메소드이용 
/*
 *     장점 : 속도가 빠르다 
 *     클래스            람다 
 *     .class 생성      .class 생성하지 않는다 (즉석)  
 *     메모리 커진다      메모리가 적다 
 *     this 참조        외부 클래스 참조 
 *     재사용            재사용이 불가능 
 */
@FunctionalInterface  // 람다로 사용한다 
interface Calc
{
	int calc(int a, int b);
	default int sum(int a,int b)
	{
		return a+b;
	}
}
/*
 *   람다는 객체 생성이 가능 => .class파일을 만들지 않는다   
 *   =>  인터페이스도 클래스의 일종 
 *   
 *   방식 
 *    매개변수가 없는 경우 
 *    () -> {}
 *    매개변수가 있는 경우 
 *    (a,b) -> {
 *      여러개 실행문장이 있을 수 있다 
 *    }
 *    
 *    리턴형이 있는 경우 
 *    ()->{return 값}
 *    ()->{값} 
 *    
 *    외부 메소드 사용 
 *    (a)->{Math.random()*a}
 *    
 *    default,static 메소드는 구현이 가능 
 *    선언만 되는 메소드 (추상메소드) => 한개만 설정 
 *    사용자 정의는 거의 없다 => 이미 만들어진 람다가 많이 존재 
 *    
 *    => 소스가 간결 
 *       실무 => Stream을 이용해서 처리 
 *       리스트에서 주로 사용 
 *       ---------------
 *       1. 정렬          ORDER BY
 *       2. 조건 필터링    WHERE 
 *       3. 값 반환       내장 함수 
 *       4. 문자열 처리    SUBSTR
 *       5. 최소/최대값    MAX,MIN
 *       6. 합계         SUM
 *       7. 평균         AVG
 *       
 *    ---------------------------------------
 *    함수형 인터페이스 
 *    인터페이스명        기능     반환값 
 *    Consumer       데이터 소비  없다   ==> 데이터를 받아서 
 *    Supplier       데이터 공급  있다   ==> 제공 
 *    Predicate      조건 검사 / 판단 boolean  ==> 조건 검사 
 *    Function       데이터 변환   있다  ==> 데이터 반환 
 *    ----------------------------------------
 *    
 *    동작 순서 
 *      |
 *    데이터 생성 
 *      |
 *    중간 연산 
 *      |  
 *        = filter : 조건에 맞는 데이터 검색 
 *        = map : 데이터 변환 
 *        = sorted : 데이터 정렬 
 *        = distinct: 중복 제거 
 *        = limit : 데이터 갯수 제한 
 *        = skip : 앞부분 데이터 건너뛴다 
 *    최종 연산 
 *      |
 *        = forEach : 데이터 반복 처리 
 *        = count : 데이터 갯수 반환 
 *        = collect : 데이터를 모아서 컬렉션 반환 
 *        = reduce : 데이터 누적 계산
 *        = max / min 
 *        
 *    결과 반환 
 *    
 *    지연실행 => 최종 연산호출시 실제 처리 
 *    일회성 => Stream 재사용 불가 
 *    실제 : 관리자 페이지 : 매출 통계 / DTO변환 / 데이터 그룹처리
 */
public class 람다_2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        // 사용 => 사칙연산 => 필요시에 메소드 정의를 변경해서 사용 
		Calc add=(a,b)->a+b;
		Calc minus=(a,b)->a-b;
		Calc gop=(a,b)->a*b;
		Calc div=(a,b)->a/b;
		
		System.out.println(add.calc(10, 20));
		System.out.println(add.sum(10, 20));
		System.out.println(minus.calc(100, 20));
		System.out.println(minus.sum(100, 20));
		System.out.println(gop.calc(10, 20));
		System.out.println(gop.calc(10, 20));
		System.out.println(div.calc(10, 3));
		System.out.println(div.sum(10, 3));
	}

}
