package com.sist.lambda;
import java.text.*;
import java.util.*;
import java.util.stream.Collectors;
/*
 *   람다식 (매개변수) -> 실행문 
 *   | 
 *   람다    : 코드를 간결하게 작성하는 방법 
 *   스트림   : 데이터를 간결하게 처리하는 방법 
 *   람다+스트림 : 자바 컬랙션 데이터 효율적 처리 
 *   
 *   => 람다 -> 람다 표현식 
 *      스트림 stream () 스트림 생성 => 컬렉션의 데이터를 읽어 온다
 *           filter() : 조건 검색 
 *           map() : 데이터 변환 
 *           sorted  데이터 정렬 
 *           distinct : 중복 제거 
 *           limit      개수 제한 => 페이지 나누기 
 *           ------------------------------------ 중간 계산 
 *           forEach  : 반복 처리 
 *           count    : 갯수 
 *           collect  : 결과값 수집 
 *           reduce  : 누적 통계 
 *           groupby  : 그룹 처리
 *           ------------------------------------ 최종 계산 
 *           
 *           다른 클래스의 메소드 참조 => 클래스명::메소드명
 *           
 *           1. 데이터 생성 
 *                |
 *               중간 연산 => 조건 
 *                |
 *               최종 연산 
 *                |
 *              결과 출력 / 컬렉션에 모아 준다 
 *              
 *           stream() => for(int i:list) 
 *          2. 람다안에 => 일반변수를 변환할 수 없다 
 *             int no=10; => final
 *             list.stream()
 *                 .map(n->no*100)
 */
class User
{
	private String name;
	private int age;
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	
	public User() {}
	public User(String name, int age) {
		super();
		this.name = name;
		this.age = age;
	}
	
}
class Order{
	private String userName;
	private int price;
	public String getUserName() {
		return userName;
	}
	public void setUserName(String userName) {
		this.userName = userName;
	}
	public int getPrice() {
		return price;
	}
	public void setPrice(int price) {
		this.price = price;
	}
	public Order(String userName, int price) {
		super();
		this.userName = userName;
		this.price = price;
	}
	public Order() {}
	
}
public class 람다_9 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        // 값을 채운다 
		List<User> users=Arrays.asList(
			      new User("홍길동",25),
			      new User("이순신",17),
			      new User("박문수",30),
			      new User("김두한",27),
			      new User("강감찬",22)
				);
		List<Order> orders=Arrays.asList(
			      new Order("홍길동", 20000),
			      new Order("이순신", 25000),
			      new Order("박문수", 30000),
			      new Order("김두한", 55000),
			      new Order("강감찬", 15000),
			      new Order("홍길동", 10000),
			      new Order("이순신", 35000),
			      new Order("박문수", 33000),
			      new Order("홍길동", 27000),
			      new Order("김두한", 45000),
			      new Order("강감찬", 38000)
			      
				);
		// 1. 성인회원만 출력 => filter
		List<User> list2=users.stream()
				         // for(User u:users)
				              .filter(u->u.getAge()>=18)
				         // if(u.getAge()>=18)
				              .collect(Collectors.toList());
		// 다른 클래스로 전송 
		// 자체 출력 
		list2.stream() // for(User u:list2)
		     .forEach(u->System.out.println(u.getName()+" "+u.getAge()));
		
		System.out.println("====== 회원 이름만 추출 =====");
		List<String> names=users.stream()
				           .map(User::getName)
				           .collect(Collectors.toList());
		names.stream()
		     .forEach(System.out::println);
		
		System.out.println("===== 특정회원의 주만 조회 =======");
		Scanner scan=new Scanner(System.in);
		System.out.print("이름 입력:");
		String n=scan.next();
		
		List<Order> kims=orders.stream()
				        .filter(o->o.getUserName().equals(n))
				        // WHERE name=''
				        .collect(Collectors.toList());
		kims.stream()
		    .forEach(k->System.out.println(k.getUserName()+" "+k.getPrice()));
		System.out.println("======== 총주문 금액 계산 =======");
		 
		 int total=orders.stream()
				  .map(Order::getPrice)
				  // SELECT TO_CHAR(SUM(price),'99,999,999') 
				  .reduce(0, Integer::sum);
		 DecimalFormat df=new DecimalFormat("##,###,###,###");
		 System.out.println("총금액:"+df.format(total));
		 
		 // 사용자별 처리 
		 int hong=0,kim=0,lee=0,kang=0,park=0;
		 for(Order o:orders)
		 {
			 if(o.getUserName().equals("홍길동"))
				 hong+=o.getPrice();
			 if(o.getUserName().equals("이순신"))
				 lee+=o.getPrice();
			 if(o.getUserName().equals("김두한"))
				 kim+=o.getPrice();
			 if(o.getUserName().equals("박문수"))
				 park+=o.getPrice();
			 if(o.getUserName().equals("강감찬"))
				 kang+=o.getPrice(); 
		 }
		 System.out.println("홍길동:"+hong);
		 System.out.println("이순신:"+lee);
		 System.out.println("김두한:"+kim);
		 System.out.println("박문수:"+park);
		 System.out.println("강감찬:"+kang);
		 
		 System.out.println("======= 람다 변환 ======");
		 Map<String,Integer> result=orders.stream()
				                    .collect(Collectors.groupingBy(Order::getUserName,
				                    		Collectors.summingInt(Order::getPrice)));
		 /*
		  *   SELECT name,SUM(price)
		  *   FROM order
		  *   GROUP BY name
		  */
		 Set<String> set=result.keySet();
		 for(String s:set)
		 {
			 System.out.println(s+"->"+result.get(s));
		 }
		 
		 System.out.println("====== 가장 많이 주문한 금액 =======");
		 // Optional<Order> => 객체 null일 경우 검사 
		 Optional<Order> maxOrder=
				         orders.stream()
				         .max(Comparator.comparing(Order::getPrice));
		 maxOrder.ifPresent(order->System.out.println(order.getPrice()));
	}

}
