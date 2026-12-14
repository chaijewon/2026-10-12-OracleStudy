package com.sist.main;
import java.util.*;
import com.sist.dao.*;
import com.sist.vo.*;
public class MainClass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        EmpDAO dao=new EmpDAO();
        List<EmpVO> list=dao.empAllData();
        // forEach
        /*
         *   for(EmpVO vo:list)
         */
        list.stream()
            .forEach(vo->System.out.println(
               	vo.getEmpno()+" "
               	+vo.getEname()+" "
               	+vo.getJob()+" "
               	+vo.getHiredate().toString()+" "
               	+vo.getSal()
             ));
        System.out.println("========= filter 1 (조건) =======");
        /*
         *         list.stream()
         *                 ||
         *   for(EmpVO vo:list)
         *   {   --------
         *           ||
         *         forEach(vo->
         *    
         *      if(vo.getSal()>=4500000) filter(vo->vo.getSal()>=4500000)
         *      {
         *         System.out.println(
                   	vo.getEmpno()+" "
                   	+vo.getEname()+" "
                   	+vo.getJob()+" "
                   	+vo.getHiredate().toString()+" "
                   	+vo.getSal()
                  );
         *      }
         *   }
         */
        list.stream()
            .filter(vo->vo.getSal()>=4500000) // if
            .forEach(vo->System.out.println(
                   	vo.getEmpno()+" "
                   	+vo.getEname()+" "
                   	+vo.getJob()+" "
                   	+vo.getHiredate().toString()+" "
                   	+vo.getSal()
                 ));
        System.out.println("======== filter 2 ========");
        list.stream()
        .filter(vo->vo.getEmpno()%2==0) // if
        .forEach(vo->System.out.println(
               	vo.getEmpno()+" "
               	+vo.getEname()+" "
               	+vo.getJob()+" "
               	+vo.getHiredate().toString()+" "
               	+vo.getSal()
             ));
        System.out.println("========= filter 3 ========");
        // 부서가 10번에서 근무하는 사원 목록 
        list.stream()
        .filter(vo->vo.getDeptno()==10) // if
        .forEach(vo->System.out.println(
               	vo.getEmpno()+" "
               	+vo.getEname()+" "
               	+vo.getJob()+" "
               	+vo.getHiredate().toString()+" "
               	+vo.getSal()
             ));
        System.out.println("======= sort 1 ======");
        list.stream()
            .sorted(Comparator.comparing(EmpVO::getSal))
            .forEach(vo->System.out.println(
               	vo.getEmpno()+" "
               	+vo.getEname()+" "
               	+vo.getJob()+" "
               	+vo.getHiredate().toString()+" "
               	+vo.getSal()
             ));
        System.out.println("======= sort 2 ======");
        // 다른 클래스의 메소드를 참조 
        // 클래스명::메소드   String::toUpperCase 
        // Integer::sum
        list.stream()     // .reversed() DESC
            .sorted(Comparator.comparing(EmpVO::getEname).reversed())
            .forEach(vo->System.out.println(
               	vo.getEmpno()+" "
               	+vo.getEname()+" "
               	+vo.getJob()+" "
               	+vo.getHiredate().toString()+" "
               	+vo.getSal()
             ));
        System.out.println("======= 중복제거 ========");
        List<String> kList=List.of("java","spring","html",
        		"oracle","javascript","vue3","react","cicd",
        		"spring ai","spring","html","java","react");
        // 일반 자바 => Set : C언어 => 자바 (람다 , LinkedList)
        kList.stream()
             .distinct() // 중복 제거 
             .forEach(System.out::println);
        System.out.println("======= 중복제거 ========");
        /*list.stream()
            .distinct()
            .forEach(vo->System.out.println(vo.getDeptno()));*/
        List<Integer> deptnos=
        		              list.stream()
        		                  .map(EmpVO::getDeptno) // 필요한 부분만 저장 
        		                  .distinct() // 중복 제거 
        		                  .toList(); // List로 반환 
        deptnos.stream()
               .forEach(System.out::println);
        /*
         *   distinct() : 중복을 제거 
         *   sorted() : 정렬 
         *   filter : 조건 
         *   ***reduce : 총합 
         *   ***average : 평균 
         *   map : 새로운 데이터 생성 
         *   forEach : 반복문 
         *   toList() : 데이터를 List로 묶어주는 경우 
         *   ***groupby() : 그룹별 처리 
         */
        // 통계 
        System.out.println("======== 총합 reduce ======");
        int total=list.stream()
        		       .map(EmpVO::getSal)
        		       .reduce(0, Integer::sum);
        System.out.println(total);
        
        double avg=list.stream()
        		       .mapToInt(EmpVO::getSal)
        		       .average()
        		       .orElse(0);
        System.out.println(avg);
        
        // 데이터베이스 검색 SQL로 처리 
        // Stream => 검색된 결과를 가공할때 주로 사용 
        // Group BY 
        
	}

}
