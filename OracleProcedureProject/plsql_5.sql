/*
   PL/SQL
      === 제어는 SQL문장으로 한다 : 전체 내용을 포함 하고 있다 
          => SELECT / 내장함수 / 연산자 
   == Procedureal Language 
   PROCEDURE : DML+DQL을 사용이 가능 
               => 기능을 함수화 
               => 값을 주입 / 값을 받는 경우 
                  IN         OUT
                             --- 값을 받는 변수 
                             --- 프로그램 : Call By Reference
                             --- 메모리 주소를 이용해서 값을 주입 
                  -- 생략이 가능
    기본 
     = 생성 
    CREATE PROCEDURE proc_name(매개변수...)
    IS 
      필요한 지역변수 설정 
    BEGIN 
      SQL을 이용한 기능 설정 
    END;
    /
     = 삭제 
     DROP PROCEDURE proc_name
     = 수정 
     CREATE OR REPLACE PROCEDURE proc_name(매개변수...)
     IS 
      필요한 지역변수 설정 
     BEGIN 
      SQL을 이용한 기능 설정 
     END;
     /
     
     장점 
     보안 / 트랜잭션처리 / 호출이 간단하다 / 재사용이 편리 
     속도가 빠르다 => 캐시메모리에 저장 
     
     단점 
     분석이 어렵다 / 가독성이 떨어진다 / 웹 개발자가 접근이 어렵다
     
     보안을 필요로 하는 업체 
     주로 사용하는 업체 : ERP 
     
     => 댓글 : 공통 , 좋아요 , 찜하기 , 예약 ...
     
     여러개 값을 받는 경우 : 프로시저 
     함수 Function : 한개의 리턴형이 있어야 한다 
       => SUBQUERY (스칼라 서브쿼리) 
       
     형식) 
        CREATE OR REPLACE FUNCTION func_name(매개변수)
        RETURN 데이터형 
        IS 
         필요한 지역변수 설정 
        BEGIN 
         SQL을 이용해서 리턴값 추출 
         RETURN 값
        END;
        /
*/
SELECT empno,ename,job,hiredate,sal,dname,loc
FROM emp JOIN dept
ON emp.deptno=dept.deptno;

SELECT empno,ename,job,hiredate,sal,
       (SELECT dname FROM dept WHERE deptno=emp.deptno) as dname,
       (SELECT loc FROM dept WHERE deptno=emp.deptno) as loc
FROM emp;

CREATE OR REPLACE FUNCTION getDname(pDeptno dept.deptno%TYPE)
RETURN VARCHAR2
IS
 pDname dept.dname%TYPE;
BEGIN 
 SELECT dname INTO pDname
 FROM dept 
 WHERE deptno=pDeptno;
 RETURN pDname;
END;
/

CREATE OR REPLACE FUNCTION getLoc(pDeptno dept.deptno%TYPE)
RETURN VARCHAR2
IS
 pLoc dept.loc%TYPE;
BEGIN 
 SELECT loc INTO pLoc
 FROM dept 
 WHERE deptno=pDeptno;
 RETURN pLoc;
END;
/
-- 소스를 간결하게 만든다 
SELECT empno,ename,job,hiredate,sal,
       getDname(deptno),getLoc(deptno)
FROM emp;

CREATE OR REPLACE FUNCTION studentTotal(
   pHakbun NUMBER
) RETURN NUMBER
IS
  pTotal NUMBER:=0;
BEGIN
  SELECT kor+eng+math INTO pTotal
  FROM student
  WHERE hakbun=pHakbun;
  
  RETURN pTotal;
END;
/
SELECT hakbun,name,kor,eng,math,studentTotal(hakbun),studentAvg(hakbun)
FROM student;

CREATE OR REPLACE FUNCTION studentAvg(
   pHakbun NUMBER
) RETURN NUMBER
IS
  pAvg NUMBER:=0;
BEGIN
  SELECT ROUND((kor+eng+math)/3) INTO pAvg
  FROM student
  WHERE hakbun=pHakbun;
  
  RETURN pAvg;
END;
/
-- 복잡한 SQL문장을 함수화 시켜서 처리하는 과정 
       