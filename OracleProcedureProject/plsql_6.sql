/*
   5장 데이터베이스 프로그램  272page 
       | FUNCTION / PROCEDURE / TRIGGER => PL/SQL 
   1) 변수 설정 
      = 일반 변수 (스칼라 변수) 
        변수명 데이터형 => no NUMBER , name VARCHAR2(20) 
      = %TYPE : 실제 테이블의 컬럼 데이터형 
        변수명 테이블명.컬럼명%TYPE
      = %ROWTYPE : 테이블 전체 컬럼 데이터형 
        변수명 테이블명%ROWTYPE
      = RECORD : 사용자 정의 데이터형 => 테이블 여러개인 경우 (JOIN)
        TYPE 변수명 IS RECORD(
           no NUMBER,
           ..
           ..
        );
      ----------------------------- ROW 1개의 값을 받을 수 있다 
      = CURSOR : ROW 여러개를 저장 => ResultSet / ArrayList
   2) 연산자 : SQL로 요청 처리 
              오라클에 있는 모든 연산이 가능 
              내장 함수도 사용 할 수 있다 
   3) 제어문 
      조건문 
        IF 조건 THEN 
          처리문장 
        END IF;
        ----------------- 단일 조건 
        IF 조건 THEN 
          처리문장
        ELSE 
          처리문장 
        END IF;
        ----------------- 선택 조건 
        IF 조건 THEN 
          처리문장 
        ELSIF 조건 THEN
          처리문장 
          ...
        ELSE
          처리문장 
        END IF;
        ----------------- 다중 조건 
        CASE 컬럼명 
        WHEN 값 THEN 처리문장 
        WHEN 값 THEN 처리문장 
        WHEN 값 THEN 처리문장 
        WHEN 값 THEN 처리문장 
        ...
        ELSE 값
        END;
        ----------------- switch 
      반복문 
        do~while 
          LOOP 
            반복문장 
            반복문장 
            EXIT WHEN 조건 
          END LOOP;
        while
          WHILE 조건 LOOP 
            처리문장 
            처리문장 
          END LOOP;
        for 
          FOR 변수 IN lo..hi LOOP 
            처리문장 
          END LOOP;
          
          FOR 변수 IN REVERSE lo..hi LOOP  역순으로 출력 
            처리문장 
          END LOOP;
-------------------------------------- 문법 
          FUNCTION : 리턴형이 있는 함수 => 내장 함수 
          생성 
            CREATE OR REPLACE FUNCTION func_name(매개변수)
            RETURN 데이터형 (NUMBER, VARCHAR2) 
            IS
             지역변수 
            BEGIN
              구현부 => SQL을 이용해서 구현 
              RETURN 값
            END;
             /
          삭제 
            DROP FUNCTION func_name
          PROCEDURE 
          생성 
            CREATE OR REPLACE PROCEDURE pro_name(매개변수)
            IS 
              변수 선언 
            BEGIN
               처리 문장 => SQL문장을 이용한다 
            END;
             /
          삭제 
            DROP PROCEDURE pro_name
            
          매개변수 
            IN => 일반 변수 => SQL에 첨부할 변수 
            OUT => 포인터변수 => 매개변수를 통해서 데이터값을 얻는 경우 
            INOUT => 첨부 , 값을 얻어오는 경우 
            기능을 만드는 경우 
          TRIGGER : 오라클 자체 실행 => 자동화 처리 
            CREATE OR REPLACE TRIGGER trigger_name 
            BEFORE|AFTER (INSERT,UPDATE,DELETE) table명 
            EACH ROW 
            BEGIN
               기본 처리 
            END;
             /
             
          ==> ERP (보안 , SQL문장을 보여주면 안되는 파트) 
          ==> TRIGGER : 자바에서 처리가 안된다 => 소스 코딩 => 분석이 어렵다 
          ==> 함수 : 소스를 간결하게 , 재사용 
                    속도가 빠르다 (캐시메모리에 저장) 
                    가독성이 떨어진다 / 웹개발자 SQL문 수정이 어렵다 
      
*/
-- 트리거 (맛집 => 좋아요 => 자동 갯수) : 같은 테이블은 처리가 안된다 
-- :OLD , :NEW 
--         새로운 데이터 
-- 이전 데이터 
CREATE TABLE 상품(
   품번 NUMBER,
   상품명 VARCHAR2(100),
   단가 NUMBER
);
CREATE TABLE 입고(
   품번 NUMBER,
   수량 NUMBER,
   금액 NUMBER
);
CREATE TABLE 출고(
   품번 NUMBER,
   수량 NUMBER,
   금액 NUMBER
);
CREATE TABLE 재고(
   품번 NUMBER,
   수량 NUMBER,
   금액 NUMBER,
   누적금액 NUMBER
);
INSERT INTO 상품 VALUES(100,'새우깡',1500);
INSERT INTO 상품 VALUES(200,'감자깡',1200);
INSERT INTO 상품 VALUES(300,'고구마깡',1000);
INSERT INTO 상품 VALUES(400,'치토스',2000);
INSERT INTO 상품 VALUES(500,'맛동산',2500);
COMMIT;
-- 입고 => 재고 자동화 처리
-- AFTER | BEFORE 
CREATE OR REPLACE TRIGGER 입고_trigger
AFTER INSERT ON 입고
FOR EACH ROW 
DECLARE
  -- 변수 설정 
  v_cnt NUMBER;
BEGIN 
  -- 구현 
  SELECT COUNT(*) INTO v_cnt
  FROM 재고 
  WHERE 품번=:NEW.품번;
  -- INSERT INTO 입고 VALUES(100,5,1500)
  -- COMMIT을 사용하면 오류 발생 => AUTOCOMMIT
  IF v_cnt=0 THEN  -- 새로운 상품이 입고되었다면 
    INSERT INTO 재고 VALUES(:NEW.품번,:NEW.수량,:NEW.금액,
           :NEW.수량*:NEW.금액);
  ELSE -- 기존의 상품이 있는 경우 
    UPDATE 재고 SET 
    수량=수량+:NEW.수량,
    누적금액=누적금액+(:NEW.수량*:NEW.금액)
    WHERE 품번=:NEW.품번; 
  END IF;
  
END; 
/

-- 출고 => 재고 자동화 처리 
INSERT INTO 입고 VALUES(100,3,1500);
COMMIT;
SELECT * FROM 입고;
SELECT * FROM 재고;

CREATE OR REPLACE TRIGGER 출고_trigger
AFTER INSERT ON 출고
FOR EACH ROW 
DECLARE
  v_cnt NUMBER;
BEGIN
  SELECT 수량 INTO v_cnt
  FROM 재고 
  WHERE 품번=:NEW.품번;
  
  IF :NEW.수량 = v_cnt THEN 
    DELETE FROM 재고 
    WHERE 품번=:NEW.품번;
  ELSE 
    UPDATE 재고  SET 
    수량=수량-:NEW.수량,
    누적금액=누적금액-(:NEW.수량*:NEW.금액)
    WHERE 품번=:NEW.품번;
  END IF;    

END;
/
-- 맛집 => 좋아요 / 댓글 / 찜하기 => 맛집에 자동으로 갯수를 등록 
-- 댓글 : 모든 사이트에 필요 => 프로시저 
INSERT INTO 출고 VALUES(100,4,1500);
COMMIT;
SELECT * FROM 재고;
/*
    입고 
    재고에 있는 상품 => UPDATE (수량 , 누적금액 증가)
    재고에 없는 상품 => INSERT 
    출고 
    재고에 남아있는지 => UPDATE 
    재고가 없는 경우  => DELETE
    
    => 웹 개발자용 => DBA => 메뉴얼 
*/