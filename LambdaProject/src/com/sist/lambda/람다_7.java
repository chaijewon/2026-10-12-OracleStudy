package com.sist.lambda;
import java.util.*;
public class 람다_7 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        List<Integer> list=Arrays.asList(1,2,3,4,5,6,7);
        // List.of(1,2,3...) Arrays.asList(1,2,3,4,5...)
        list.stream()
            .filter(n->n%2==0)
            .map(n->n*n)
            .forEach(System.out::println);
        
        for(int i:list) // list.stream()
        {
        	if(i%2==0) // filter(n->n%2==0) => 조건이 있는 경우 
        	{
        		i=i*i; // map(n->n*n) => 데이터를 변환 
        		System.out.println(i); //forEach(System.out::println);
        	}
        }
        // => king => KING => map
	}

}
