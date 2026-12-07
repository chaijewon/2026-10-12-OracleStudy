-- 12-07 PL/SQL 
/*
     공통으로 사용되는 부분 => 반복적 => 메소드와 동일한 역할 
     1. PL/SQL의 기초 
        => 프로시저를 만드는 언어 (기능 => 함수 = 재사용이 가능) 
        => 오라클에 저장 => 지우기전까지는 계속 저장  
        => 프로그램은 SQL문장으로 제작 => 명령어를 모아서 처리 
        => 속도가 빠르다 / 보안 
        => 단점 : 웹 개발자가 수정하기 어렵다 , 가독성이 떨어진다 
     2. FUNCTION : 리턴형이 있는 경우 (내장함수의 대부분) => 처리 결과값 
     3. PRICEDURE : 리턴형이 없다 (void)
     4. TRIGGER : 자동화 처리 => 자바자체에 소스 코딩이 없다 
                  출고 = 재고(자동) , 입고 = 재고(자동) 
                  ** 같은 테이블 사용이 안된다 
                  ** 맛집 (좋아요 , 찜 , 댓글의 갯수 확인) 
     1) 형식 (비절차적 언어) 
        DECLARE  ================> void display()
          => 선언부 : 변수 선언 
        BEGIN 
          => 구현부 : SQL문장으로 주로 사용 
          => 예외처리가 가능 
        END; 
        
        # 변수의 종류 
          = 일반 변수 (스칼라 변수) 
            변수 데이터형(VRACHAR2,DATE, NUMBER , CLOB) 
            empno NUMBER(4)
          = %TYPE : 실제 테이블의 컬럼의데이터형을 가지고 온다 
            변수 테이블명.컬럼명%TYPE 
            ** 가장 많이 사용되는 변수 
            vempno emp.empno%TYPE 
          = %ROWTYPE => 테이블에 있는 모든 컬럼의 데이터형을 읽어 온다 
            변수 테이블%ROWTYPE 
            vemp emp%ROWTYPE ==> VO 
            ** 단점은 1개의 테이블만 가능 
          = RECORD : 테이블 여러개 연결 : JOIN , SUBQUERY 
            ** 사용자 정의 데이터형 
          = CURSOR : ROW 를 여래개 동시에 저장 
            ** ResultSet / ArrayList
      PL/SQL = 변수 처리 방법  
*/
SET SERVEROUTPUT ON;
-- 실제 변수 사용 => 일반 변수 
DECLARE
  -- 선언부 
    vempno    NUMBER(4);
    vename    VARCHAR2(20);
    vjob      VARCHAR2(20);
    vhiredate DATE;
  -- 같을 1개만 받을 수 있다 
BEGIN
    SELECT
        empno,
        ename,
        job,
        hiredate
    INTO
        vempno,
        vename,
        vjob,
        vhiredate
    FROM
        emp
    WHERE
        empno = 1001;
  
  -- 출력 
  -- System.out.println()
    dbms_output.put_line('****** 결과값 ******');
    dbms_output.put_line('사번:' || vempno);
    dbms_output.put_line('이름:' || vename);
    dbms_output.put_line('직위:' || vjob);
    dbms_output.put_line('입사일:' || vhiredate);
END;
/
-- 일반 변수는 매개변수 => 함수 
-- %TYPE : 가장 많이 사용되는 변수 => 실제 컬럼의 데이터형 읽기 
-- 사용법 : 테이블명.컬럼명%TYPE 
DESC customer;
/*
   CUSTID  NOT NULL NUMBER(3)    
   NAME             VARCHAR2(40) 
   ADDRESS          VARCHAR2(50) 
   PHONE            VARCHAR2(20) 

*/
DECLARE
    vcustid  customer.custid%TYPE;
    vname    customer.name%TYPE;
    vaddress customer.address%TYPE;
    vphone   customer.phone%TYPE;
BEGIN 
  -- 구현부 => row 1개만 설정 => 여러개 (cursor)
    SELECT
        custid,
        name,
        address,
        phone
    INTO
        vcustid,
        vname,
        vaddress,
        vphone
    FROM
        customer
    WHERE
        custid = 1;
  
  -- 출력 
    dbms_output.put_line('****** 결과값 ******');
    dbms_output.put_line('번호:' || vcustid);
    dbms_output.put_line('이름:' || vname);
    dbms_output.put_line('주소:' || vaddress);
    dbms_output.put_line('전화:' || vphone);
END;
/
-- 한개의 테이블에서 컬럼의 전체 데이터형을 저장 => %ROWTYPE 
DECLARE
    vcustomer customer%rowtype;
BEGIN
    SELECT
        *
    INTO vcustomer
    FROM
        customer
    WHERE
        custid = 2;
   -- 화면 출력 
    dbms_output.put_line('****** 결과값 ******');
    dbms_output.put_line('번호:' || vcustomer.custid);
    dbms_output.put_line('이름:' || vcustomer.name);
    dbms_output.put_line('주소:' || vcustomer.address);
    dbms_output.put_line('전화:' || vcustomer.phone);
END;
/
-- 거의 사용빈도가 없다 => CURSOR : 여러개를 한번에 가지고 오는 경우 
-- 사용자 정의 데이터형 RECORD => 여러개 테이블 연동 (JOIN) 
/*
      자바의 VO,DTO
         | = JSON 
      자바스크립트 => TypeScript 
      
      
      ***= 자바 연동 프로그램 : JDBC 
      = 오라클 데이터베이스 프로그램 : PL/SQL 
        = 자바 연동 
          PreparedStatement
          CallableStatement 
      = 자바 웹 연동 프로그램 : JDBC+JSP 
*/
-- RECORD : 사용자 정의 
/*
   테이블 1개 : 스칼라변수 , %TYPE , %ROWTYPE 
   테이블 여러개 : RECORD / CURSOR
   TYPE record명 IS RECORD(
      변수 데이터형 ,
      변수 데이터형 ,
      ...
   )
*/
DECLARE
    TYPE empdept IS RECORD (
            empno    emp.empno%TYPE,
            ename    emp.ename%TYPE,
            job      emp.job%TYPE,
            hiredate emp.hiredate%TYPE,
            sal      emp.sal%TYPE,
            dname    dept.dname%TYPE,
            loc      dept.loc%TYPE
    );
  -- RECORD 변수 선언 
    ed empdept;
BEGIN
    SELECT
        empno,
        ename,
        job,
        hiredate,
        sal,
        dname,
        loc
    INTO ed
    FROM
             emp
        JOIN dept ON emp.deptno = dept.deptno
    WHERE
        empno = &사번;
  --  출력 
    dbms_output.put_line('****** 결과값 ******');
    dbms_output.put_line('사번:'||ed.empno);
    dbms_output.put_line('이름:'||ed.ename);
    dbms_output.put_line('직위:'||ed.job);
    dbms_output.put_line('입사일:'||ed.hiredate);
    dbms_output.put_line('급여:'||TO_CHAR(ed.sal,'L99,999,999'));
    dbms_output.put_line('부서명:'||ed.dname);
    dbms_output.put_line('근무지:'||ed.loc);
END;
/
/*
    ROW 한개에 대한 변수 설정 
    스칼라 변수 : 일반 변수 => 변수명 데이터형 
    %TYPE : 실제 테이블 컬럼의 데이터 읽기 => 변수명 테이블명.컬럼명%TYPE
    %ROWTYPE : 1개의 테이블 전체 컬럼 데이터형 가지고 온다 
    RECORD : 테이블이 여러개인 경우 => JOIN 
    ROW를 여러개 가지고 오는 경우  : CURSOR => for
*/