/*
    연산자 / 제어문 => 실제 함수 : FUNCTION , PROCEDURE 
    PL/SQL에서 사용하는 연산자 / 제어문 
    1) 연산자 
       = 산술연산자 : + , - , * , /
       = 비교연산자 : = , <> , < , > , <= ,>=
       = 논리연산자 : AND , OR , NOT 
       = NULL : IS NULL , IS NOT NULL
       = BETWEEN ~ AND 
       = LIKE 
       = IN 
    2) 내장 함수 
       = 문자 함수 : SUBSTR , INSTR , LENGTH
       = 날짜 함수 : SYSDATE , MONTHS_BETWEEN 
       = 숫자 함수 : CEIL , ROUND , MOD 
       = 변환 함수 : TO_CHAR , TO_DATE 
       = 기타 함수 : NVL , CASE
       = 집계 함수 : COUNT , SUM , AVG , MAX 
       
    3) 제어문 => 자바와 동일 => {}을 사용하지 않는다 
       조건문 
         단일 조건문 
           형식) 
                 IF 조건문 THEN 
                   처리 문장
                   처리 문장 
                 END IF;
         선택 조건문 
           형식) 
                 IF 조건문 THEN 
                   처리문장 
                 ELSE 
                   처리문장 
                 END IF;
         다중 조건문 
           형식) 
                 IF 조건문 THEN 
                    처리 문장 
                 ELSIF 조건문 THEN 
                 -----
                    처리 문장 
                 ELSIF 조건문 THEN 
                    처리 문장 
                 ELSIF 조건문 THEN 
                    처리 문장 
                 ...
                 ELSE 
                    처리문장 
                 END IF;
                 
       반복문 
         do~while : basic 
           형식) 
                 LOOP
                  처리문장 
                  처리문장 
                  EXIT[조건] => 종료 
                 END LOOP
         while : 반복 횟수가 없는 경우
                 WHILE 조건 LOOP 
                   처리 문장 
                   처리 문장
                 END LOOP;
         for : 반복 횟수가 지정된 경우 
            형식) 
                 FOR i IN 1..9 LOOP  => 1~9
                   처리 문장
                 END LOOP;
                 
                 FOR i IN REVERSE 1..9 LOOP  => 9...
                   처리 문장
                 END LOOP;
                 
                 FOR 변수 IN cursor 
                    처리문장 
                 END LOOP; for-each 
        변수의 초기화 
          no NUMBER=1 (X)
          no NUMBER:=1 (O)
                   --
                 
*/
-- 단일 조건문 
-- int a=10 ==> vempno emp.empno%TYPE:=1
-- 문자열 / 날짜 => 반드시 ''
SET SERVEROUTPUT ON;
DECLARE
  vename emp.ename%TYPE;
  vjob emp.job%TYPE;
  vdeptno emp.deptno%TYPE;
  -- 초기값 &empno : Scanner : 입력값을 받아서 처리 
  vempno emp.empno%TYPE:=&empno;
  vdname dept.dname%TYPE;
BEGIN
  SELECT ename,job,deptno INTO vename,vjob,vdeptno 
  FROM emp
  WHERE empno=vempno;
  -- 따로 수행 => 한문장이 독립적으로 
  IF vdeptno=10 THEN
     vdname:='영업부1';
  END IF;
  
  IF vdeptno=20 THEN
     vdname:='영업부2';
  END IF;
  
  IF vdeptno=30 THEN
     vdname:='영업부3';
  END IF;
  
  IF vdeptno=40 THEN
     vdname:='영업부4';
  END IF;
  
  IF vdeptno=50 THEN
     vdname:='영업부5';
  END IF;
  
  IF vdeptno=60 THEN
     vdname:='영업부6';
  END IF;
  
  IF vdeptno=70 THEN
     vdname:='영업부7';
  END IF;
  
  IF vdeptno=80 THEN
     vdname:='영업부8';
  END IF;
  
  DBMS_OUTPUT.PUT_LINE('******* 결과 ******');
  DBMS_OUTPUT.PUT_LINE('이름:'||vename);
  DBMS_OUTPUT.PUT_LINE('직위:'||vjob);
  DBMS_OUTPUT.PUT_LINE('부서명:'||vdname);
  DBMS_OUTPUT.PUT_LINE('부서번호:'||vdeptno);
END;
/

-- 다중 조건문 
DECLARE
  vename emp.ename%TYPE;
  vjob emp.job%TYPE;
  vdeptno emp.deptno%TYPE;
  -- 초기값 &empno : Scanner : 입력값을 받아서 처리 
  vempno emp.empno%TYPE:=&empno;
  vdname dept.dname%TYPE;
BEGIN
  SELECT ename,job,deptno INTO vename,vjob,vdeptno 
  FROM emp
  WHERE empno=vempno;
  -- 한개의 문장으로 처리 => 해당 조건이 있는 경우에만 처리 
  IF vdeptno=10 THEN
     vdname:='영업부1';
  ELSIF vdeptno=20 THEN
     vdname:='영업부2';
  ELSIF vdeptno=30 THEN
     vdname:='영업부3';
  ELSIF vdeptno=40 THEN
     vdname:='영업부4';
  ELSIF vdeptno=50 THEN
     vdname:='영업부5';
  ELSIF vdeptno=60 THEN
     vdname:='영업부6';
  ELSIF vdeptno=70 THEN
     vdname:='영업부7';
  ELSIF vdeptno=80 THEN
     vdname:='영업부8';
  END IF;
  
  DBMS_OUTPUT.PUT_LINE('******* 결과 ******');
  DBMS_OUTPUT.PUT_LINE('이름:'||vename);
  DBMS_OUTPUT.PUT_LINE('직위:'||vjob);
  DBMS_OUTPUT.PUT_LINE('부서명:'||vdname);
  DBMS_OUTPUT.PUT_LINE('부서번호:'||vdeptno);
END;
/
-- CAES문장이 많이 사용 => TRIGGER 
DECLARE
  vename emp.ename%TYPE;
  vjob emp.job%TYPE;
  vdeptno emp.deptno%TYPE;
  -- 초기값 &empno : Scanner : 입력값을 받아서 처리 
  vempno emp.empno%TYPE:=&empno;
  vdname dept.dname%TYPE;
BEGIN
  SELECT ename,job,deptno INTO vename,vjob,vdeptno 
  FROM emp
  WHERE empno=vempno;
  -- 한개의 문장으로 처리 => 해당 조건이 있는 경우에만 처리 
  vdname:=CASE vdeptno
          WHEN 10 THEN '영업부1'
          WHEN 20 THEN '영업부2'
          WHEN 30 THEN '영업부3'
          WHEN 40 THEN '영업부4'
          WHEN 50 THEN '영업부5'
          WHEN 60 THEN '영업부6'
          WHEN 70 THEN '영업부7'
          WHEN 80 THEN '영업부8'
          ELSE '신입'
          END;
  
  DBMS_OUTPUT.PUT_LINE('******* 결과 ******');
  DBMS_OUTPUT.PUT_LINE('이름:'||vename);
  DBMS_OUTPUT.PUT_LINE('직위:'||vjob);
  DBMS_OUTPUT.PUT_LINE('부서명:'||vdname);
  DBMS_OUTPUT.PUT_LINE('부서번호:'||vdeptno);
END;
/