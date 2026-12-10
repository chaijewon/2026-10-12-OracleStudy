-- 8장 트랜잭션 
/*
    하나의 논리적인 작업을 처리하기 위한 SQL 명령어 
    예) 
         A 계좌에서 10만원 B 계좌로 이체
         A 계좌 =>  10만원 차감 
         B 계좌 => 10만원 추가 
         ----------------------- 동시에 처리 => 정상 거래
         => 성공 (저장) / 실패 (SQL 취소) 
            | COMMIT     | ROLLBACK 
         => DML에서만 가능 (INSERT , UPDATE , DELETE) :웹 개발자 
            금융권 = 국세청 , 국민연금 .... 은행 
            학교 , 공기업 ..
         => DDL => 자동 처리 
     트랜잭션의 특성 ACID (정보처리 기사) 
     A => 원자성 => 모든 성공 , 모두 실패 
     C => 일관성 => 데이터의 일관성 유지
     I => 고립성 => 동시에 실행되는 트랜잭션간의 간섭 최소화 
     D => 지속성 => COMMIT 된 데이터는 영구적으로 보존 
     
     트랜잭션 주요 명령어 
     COMMIT : 실제 저장 
     ROLLBACK : 전체 명령 취소 
     SAVEPOINT : 중간 저장지점 설정 
     ROLLBACK TO 지정한 저장 지점까지 취소 
     
     *** 오라클은 COMMIT / ROLLBACK결정 
         자바 AutoCommit 이다 => 트랜잭션 프로그램을 구현 
         COMMIT후에는 ROLLBACK은 안된다 
*/
CREATE TABLE member2(
   id NUMBER PRIMARY KEY,
   name VARCHAR2(20) NOT NULL,
   point NUMBER DEFAULT 0
);
-- 데이터 입력 => 오라클에서 데이터 저장 => 
-- 임시 저장 (자바에서는 값을 못가지고 온다)
-- 자바 => 메모리에 저장된 상태 => COMMIT 
INSERT INTO member2 VALUES(1,'홍길동',5000);
INSERT INTO member2 VALUES(2,'이순신',3000);

SELECT * FROM member2;
COMMIT;

-- 포인트 적립 
UPDATE member2 SET 
point=point+1000
WHERE id=1;
COMMIT;
SELECT * FROM member2;

-- 취소 => 원상복귀
ROLLBACK;

-- SAVEPOINT 
/*
    A 주문 
    B 주문 
    C 주문 
    
    C에서 문제 발생 => C작업만 취소 => A,B유지 
*/
CREATE TABLE product(
   id NUMBER PRIMARY KEY,
   name VARCHAR2(200),
   stock NUMBER 
);

INSERT INTO product VALUES(1,'노트북',10);
INSERT INTO product VALUES(2,'마우스',20);
INSERT INTO product VALUES(3,'키보드',15);
COMMIT;

-- 노트북 구매 
UPDATE product 
SET stock=stock-1
WHERE id=1;

SAVEPOINT A;
-- 마우스 구매
UPDATE product 
SET stock=stock-2
WHERE id=2;

SAVEPOINT B; -- 복귀지점 설정 
-- 키보드 구매 
UPDATE product 
SET stock=stock-3
WHERE id=3;

SELECT * FROM product;

ROLLBACK TO A; -- 일부만 취소 

--삭제 => TRUNCATE => COMMIT
DELETE FROM product;
ROLLBACK;
-- COMMIT 이후에는 ROLLBACK 사용이 안된다 

DROP TABLE product;
DROP TABLE member2;

-- 답변형 게시판 
-- gi DESC , gi ASC
/*                         gi   gs  gt  no  root depth
     AAAAA                 2    0   0   1    0     3
       =>RRRRRR            2    1   1   9    1     0
       =>BBBBBB            2    2   1   2    1     1
       
         =>CCCCCCC         2    3   2   3    2     0
       =>DDDDDD            2    4   1   4    1     1
         => PPPPPP         2    5   2   5    4     0
       
     TTTTTT                 1   0       6    0     1
        => UUUUUU           1   1       7    6     1
         => OOOOOOO         1   2       8    7     0
         
    1. 물리적 설계 
       인덱스 
         = 대량의 데이터 => 검색 (검색컬럼) 
         = JOIN => join컬럼 
         = 검색시 null이 많은 경우 
         = INSERT/UPDATE/DELETE => 인덱스 변경 REBUILD => 속도가 느려진다
         = 데이터량이 작은 경우 => 속도가 느려진다 
*/

CREATE TABLE QnABoard(
  no NUMBER, -- 식별자 
  name VARCHAR2(51) CONSTRAINT qb_name_nn NOT NULL,
  subject VARCHAR2(4000) CONSTRAINT qb_sub_nn NOT NULL,
  content CLOB CONSTRAINT qb_content_nn NOT NULL,
  pwd VARCHAR2(10) CONSTRAINT qb_pwd_nn NOT NULL,
  regdate DATE DEFAULT SYSDATE,
  hit NUMBER DEFAULT 0,
  group_id NUMBER, -- 답변 그룹 
  group_step NUMBER DEFAULT 0, -- 답변 순서
  group_tab NUMBER DEFAULT 0, -- 답변  Lebel 
  root NUMBER DEFAULT 0, -- 상위 게시물 번호 
  depth NUMBER DEFAULT 0, -- 답변의 갯수
  CONSTRAINT qb_no_pk PRIMARY KEY(no)
);
CREATE SEQUENCE qna_no_seq
    START WITH 1
    INCREMENT BY 1
    NOCYCLE
    NOCACHE;
/*
    C : NOT NULL , CHECK 
    P : PRIMARY KEY 
    R : FOREIGN KEY
    
    = table 정보 저장    user_tables
    = sequence 정보 저장 user_sequences 
    = view 정보 저장   user_views 
    = index 정보 저장  user_indexes
    = constranit      user_constranits
    = function / procedure 
*/
-- SELECT * FROM user_constraints
-- WHERE table_name='QNABOARD';
CREATE TABLE replyboard(
   no NUMBER,
   name VARCHAR2(50) CONSTRAINT rb_name_nn NOT NULL,
   subject VARCHAR2(2000) CONSTRAINT rb_sub_nn NOT NULL,
   content CLOB CONSTRAINT rb_cont_nn NOT NULL,
   pwd VARCHAR2(10) CONSTRAINT rb_pwd_nn NOT NULL,
   regdate DATE DEFAULT SYSDATE,
   hit NUMBER DEFAULT 0,
   CONSTRAINT rb_no_pk PRIMARY KEY(no)
);
CREATE TABLE reply(
  no NUMBER,
  rno NUMBER,
  id VARCHAR2(20),
  name VARCHAR2(51) CONSTRAINT reply_name_nn NOT NULL,
  msg CLOB CONSTRAINT reply_msg_nn NOT NULL,
  regdate DATE DEFAULT SYSDATE,
  CONSTRAINT reply_no_pk PRIMARY KEY(no),
  CONSTRAINT reply_rno_fk FOREIGN KEY(rno)
  REFERENCES replyboard(no),
  CONSTRAINT reply_id_fk FOREIGN KEY(id)
  REFERENCES member(id)
)




