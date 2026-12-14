package com.sist.lambda;
import java.util.*;
public class 람다_8 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        List<String> list=
        		Arrays.asList("박문수","이순신","홍길동","강감찬","김두한");
        list.sort(String::compareTo); // 메소드 참조 ::
        System.out.println(list);
        /*
         *   박문수 < 이순신 -
         *   박문수 > 강감찬 +    => 가나다라순 
         *   박문수 == 박문수 0
         */
        List<Integer> data=Arrays.asList(1,2,3,4,5,6,7);
        int sum=data.stream()
        		    .reduce(0, (a,b)->a+b);
        //  초기값 , 
        System.out.println(sum);
        // reduce는 누적 
        /*
         *   1. 정렬  sort(String::compareTo) 
         *   2. 통계  reduce(0, (a,b)->a+b)
         *   3. 변환  map()
         *   4. 조건  filter()
         */
        
	}

}
