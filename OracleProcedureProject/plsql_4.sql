-- cursor : row를 여러개 저장하는 경우 
-- PROCEDURE에서 주로 사용 
/*
    커서 생성 => ResultSet 
    형식)
         CURSOR 커서명 IS 
            SELECT * FROM emp => 실행 결과를 cursor에 저장 
*/
SET SERVEROUTPUT ON;
DECLARE
  vemp emp%ROWTYPE;
  CURSOR cur IS
    SELECT * FROM emp;
BEGIN 
  FOR vemp IN cur LOOP
   DBMS_OUTPUT.PUT_LINE(vemp.empno||' '||
                       vemp.ename||' '||
                       vemp.job);
  END LOOP;
END;
/
--PL/SQL 
/*
     DEDECLARE
     
     함수 (FUNCTION) : 내장 함수 = 사용자 정의 
        => 스칼라 서브 쿼리 대신 
     CREATE [OR REPLACE] FUNCTION func_name(매개변수)
     IS
       선언부 => 지역변수
     BEGIN
         처리 
         RETURN 값
     END;
     프로시저 (PROCEDURE)
     CREATE [OR REPLACE] PROCEDURE proc_name(매개변수)
     IS
       선언부 => 지역변수
     BEGIN
         처리 
     END;
     트리거 (TRIGGER): 자동화 처리 (오라클 자체)
     CREATE [OR REPLACE] TRIGGER tigger
     IS
       선언부 => 지역변수
     BEGIN
         처리 
         RETURN 값
     END;
     
     변수/매개변수 : %TYPE,스칼라변수 , CURSOR 
     제어문 : IF / IF~ELSE , CASE , FOR 
                            | switch와 동일 
                            
     270page 
     1. FUNCTION 
        = 리턴값이 존재 = SELECT 안에서 주로 사용 
        = 내장함수 / 사용자 정의 함수 
        = INSERT/UPDATE/DELETE는 사용할 수 없다 
        = 계산 ,변환 , 조회 
     2. PROCEDURE 
        = 작업 수행용 = 리턴형이 없다 
        = 데이터변경 / 트랜잭션 처리 
        = 공통으로 적요되는 기능 
          (댓글 , 좋아요 , 찜하기) = 웹에서 적용 
     3. TRIGGER
        = INSERT / UPDATE / DELETE에서만 사용이 가능 
        = 다른 테이블의 데이터를 변경 
        = 자동으로 오라클에서 처리 
          입고 = 재고 
          출고 = 재고 
          맛집 = 좋아요 
        = 자바에서 소스 코딩을 하지 않는다 = 분석하기 까다롭다 
          호불호 => 보안이 좋다 / 가독성이 떨어진다
          웹 개발자가 수정하기 어렵다 
*/
CREATE TABLE student(
   hakbun NUMBER,
   name VARCHAR2(51) CONSTRAINT std_name_nn NOT NULL,
   kor NUMBER(3),
   eng NUMBER(3),
   math NUMBER(3),
   CONSTRAINT std_hakbun_pk PRIMARY KEY(hakbun),
   CONSTRAINT std_kor_pk CHECK(kor>=0),
   CONSTRAINT std_eng_pk CHECK(eng>=0),
   CONSTRAINT std_math_pk CHECK(math>=0)
);
CREATE SEQUENCE std_hakbun_seq
   START WITH 1
   INCREMENT BY 1
   NOCYCLE
   NOCACHE;
-- PROCEDURE => INSERT  272page 
CREATE OR REPLACE PROCEDURE studentInsert(
   pName student.name%TYPE,
   pKor student.kor%TYPE,
   pEng student.eng%TYPE,
   pMath student.math%TYPE
)
IS 
BEGIN
   INSERT INTO student 
   VALUES(std_hakbun_seq.nextval,pName,pKor,pEng,pMath);
   COMMIT;
END;
/

-- 호출 -- 자바에서 => studentInsert('홍길동',90,80,70); 호출 : SQL문장을 알 수 없다
CALL studentInsert('홍길동',90,80,70);
-- 수정 : UPDATE 
CREATE OR REPLACE PROCEDURE studentUpdate(
   pName student.name%TYPE,
   pKor student.kor%TYPE,
   pEng student.eng%TYPE,
   pMath student.math%TYPE,
   pHakbun student.hakbun%TYPE
)
IS
BEGIN 
  UPDATE student SET 
  name=pName,
  kor=pKor,
  eng=pEng,
  math=pMath
  WHERE hakbun=pHakbun;
  
  COMMIT;
END;
/
-- CallableStement
CALL studentUpdate('홍길수',90,90,90,1);
-- 삭제 : DELETE
CREATE OR REPLACE PROCEDURE studentDelete(
   pHakbun student.hakbun%TYPE
)
IS
BEGIN
  DELETE FROM student 
  WHERE hakbun=pHakbun;
  COMMIT;
END;
/
CALL studentDelete(1);
-- 출력 : SELECT
/*
    IN / OUT / INOUT 
               | 값 주입 / 값을 저장후에 읽을 수 있다 
         | Call By Reference : 주소를 주입 => 실제 결과값을 담아 둔다 
         | C언어 = pointer 
    | 생략이 가능 => SQL문장에 필요한 값을 대입  
*/
-- 리턴형이 없다 => 매개변수를 이용해서 결과값을 받는다 
CREATE OR REPLACE PROCEDURE studentSelect(
   pHakbun student.hakbun%TYPE,
   pName OUT student.name%TYPE,
   pKor OUT student.kor%TYPE,
   pEng OUT student.eng%TYPE,
   pMath OUT student.math%TYPE
)
IS
BEGIN 
  SELECT name,kor,eng,math INTO pName,pKor,pEng,pMath 
  FROM student 
  WHERE hakbun=pHakbun;
END;
/
SELECT * FROM student;

VARIABLE pName VARCHAR2;
VARIABLE pKor NUMBER;
VARIABLE pEng NUMBER;
VARIABLE pMath NUMBER;
-- EXECUTE : SELECT문장 => 프로시저 호출 
EXECUTE studentSelect(2,:pName,:pKor,:pEng,:pMath);
PRINT pName;
PRINT pKor;
PRINT pMath;
PRINT pEng;

