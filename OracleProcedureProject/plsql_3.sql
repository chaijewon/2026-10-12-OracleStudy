-- 반복문 
/*
    1. 기본 LOOP 
       LOOP 
         처리문장 
         처리문장 
         EXIT[조건] => 종료 
       END LOOP;
    2. WHILE 
       WHILE 조건 LOOP
         처리문장 
         처리문장 
       END LOOP;
    3. FOR
       FOR i IN 1..9 LOOP for(int i=1;i<=9;i++)
       END LOOP;
       
       FOR i IN REVERSE 1..9 LOOP for(int i=9;i>=1;i--)
       END LOOP;
*/
-- LOOP (do~while) 
SET SERVEROUTPUT ON;
DECLARE 
  sno NUMBER:=1; -- int sno=1
  eno NUMBER:=10;
BEGIN 
    LOOP 
       DBMS_OUTPUT.PUT_LINE(sno);
       -- sno++
       sno:=sno+1;
       -- 종료 : 조건 
       EXIT WHEN sno>eno; 
    END LOOP;
END;
/
-- WHILE 문 
DECLARE
  no NUMBER:=1;
BEGIN 
  WHILE no<=10 LOOP
    DBMS_OUTPUT.PUT_LINE(no);
    no:=no+1; -- no++
  END LOOP;
END;
/
-- FOR 
DECLARE
BEGIN
  FOR i IN 1..10 LOOP
    DBMS_OUTPUT.PUT_LINE(i);
  END LOOP;
END;
/

DECLARE
BEGIN
  FOR i IN REVERSE 1..10 LOOP
    DBMS_OUTPUT.PUT_LINE(i);
  END LOOP;
END;
/

-- 1~100사이의 짝수합 , 홀수합 , 전체 합 
DECLARE -- 재사용이 불가능 => 연습용 (문법)
  total NUMBER:=0;
  even NUMBER:=0;
  odd NUMBER:=0;
BEGIN 
  FOR i IN 1..100 LOOP
    total:=total+i;
    
    IF MOD(i,2)=0 THEN
      even:=even+i;
    ELSE 
      odd:=odd+i;
    END IF;
  END LOOP;
  DBMS_OUTPUT.PUT_LINE('총합:'||total);
  DBMS_OUTPUT.PUT_LINE('짝수합:'||even);
  DBMS_OUTPUT.PUT_LINE('홀수합:'||odd);
END;
/

