-- 2026-12-01 DDL / DML 
/*
     SQL 명령어 
     DQL : 데이터 조회 (검색) 
           ***SELECT
           1) 형식 
              SELECT * | column_list 
              FROM table_name|view_name|SELECT ~
              [
                 WHERE 조건 
                 GROUP BY 컬럼
                 HAVING 그룹 조건 
                 ORDER BY 컬럼 (ASC|DESC)
              ]
           2) 두개 이상 테이블 연결 (JOIN , SUBQUERY) 
              JOIN : 테이블간의 데이터 연결 => 추출 
                = INNER JOIN : 교집합 (null값은 제외)
                  SELECT A.col,B.col
                  FROM A JOIN B
                  ON A.col=B.col
                  -------------------
                = OUTER JOIN : 교집합 + NULL 처리 
                  SELECT A.col,B.col
                  FROM A LEFT OUTER JOIN B
                  ON A.col=B.col
                  
                  SELECT A.col,B.col
                  FROM A RIGHT OUTER JOIN B
                  ON A.col=B.col
                  
                  => 같은 값이 있는 경우 => ROW 전체 읽을 수 있다
              ***SUBQUERY : SQL을 연결해서 만든 객체 
                  단일행 서브쿼리 
                  다중행 서브쿼리 
                  ------------------ WHERE => 조건에 해당되는 데이터 추출 
                  인라인뷰 
                  ------------------ FROM => 보안 , 테이블 대신 사용 
                  스칼라 서브쿼리 
                  ------------------ SELECT => JOIN , 컬럼 대신 사용 
           3) GROUP 별 통계 : => 주로 사용 , 집계함수 
                             => 그룹별 조건은 HAVING 
           4) 연산자 , 내장 함수 
              연산자 
                산술 : + , - , * , /
                비교 : = , <> , < , > , <= , >=
                논리 : AND , OR 
                범위 : BETWEEN ~ AND 
                여러개 포함 : IN
                유사문자 검색 : LIKE 
                NULL : IS NULL , IS NOT NULL 
                부정 : NOT
              내장 함수 
                문자 : SUBSTR() , LENGTH() , INSTR() , REPLACE()
                날짜 :  SYSDATE , MONTHS_BETWEEN()
                숫자 :  CEIL() , ROUND() , MOD()
                변환 : TO_CHAR()
                기타 : NVL()
                집계 : COUNT() , MAX() , AVG() , SUM()
     DDL : 테이블 , 뷰, 시퀀스 , 인덱스 (객체)
           객체를 생성 , 수정 , 삭제 
           ***CREATE , DROP , ALTER , TRUNCATE , RENAME
           1) 형식 
              CREATE TABLE table_name 
              (
                   컬럼명 데이터형 [제약조건],
                   컬럼명 데이터형 [제약조건],
                   컬럼명 데이터형 [제약조건],
                   컬럼명 데이터형 [제약조건],
                   [제약조건],
                   [제약조건]
                   ...
               ) 
               1.제약조건은 한 컬럼에 여러개 사용이 가능 
               2.테이블명 , 컬럼명 
                 = 30byte내외 
                 = 한글 , 알파벳이 가능 => 한글 (리눅스에서 깨질 수 있다)
                 = 문자로 시작 
                 = 숫자 사용이 가능 => 앞에 사용 불가능 
                 = 키워드는 사용 금지 
                 = 특수 문자 사용이 가능 ( _ , $ ) _를 많이 사용 
                 = 대소문자 구분은 없다 (기억 => 오라클 자체 저장 => 대문자로 저장)
                   테이블 정보 확인 (반드시 대문자로)
                   테이블 정보 : user_tables user_indexes , user_views...
                 = 공백은 허용하지 않는다 
                 ** 테이블명과 컬럼명이 동일할 수 있다 
                 ** 테이블명은 같은 데이터베이스안에서 유일 
                 ** 테이블안에서 같은 컬럼명은 사용이 불가능 
           2) 데이터형 
                 ---------------------------------
                 문자 저장 
                   CHAR(1~2000byte) 
                      = 고정 길이 문자 , 성별 , 상태 , y/n ... 글자수가 같은 경우 
                   VARCHAR2(1~4000byte) 
                      = 가변 길이 문자 , 이름 , 주소 , 이메일 ... 글자수가 다른 경우 주로 사용
                      = 표준 
                      = 한글은 한글자 3byte사용 
                   CLOB (4GA) : 긴문자 => 가변 길이 문자 , 줄거리, 자소서 , 회사 소개
                   
                   *** 자바와 연동 : String 
                   
                   사용법 
                     sex CHAR(6) => 남자/여자 
                     admin CHAR(1) => y/n
                     
                     name VARCHAR2(50) 
                     address VARCHAR2(200) 
                     
                     story CLOB 
                     content CLOB 
                 ---------------------------------
                 숫자 저장 
                    NUMBER ==> 정수 / 실수 => 나이 , 수량 , 가격 , 게시물번호 , 영화번호
                    NUMBER(5) ==> 최대 5자리 정수 => 재고 수량 
                    NUMBER(8,2)==> 전체 8자리 , 소수점 2자리 상품 가격 , 평점 
                    NUMBER(10,0) => 정수만 10자리 => 회원번호 
                    
                    NUMBER(10,2) 
                        =>  정수는 8자리 , 소수점 2자리 사용이 가능  
                        
                    no NUMBER 
                    score NUMBER(2,1) 5.0 , 4.9 ....
                    *** NUMBER => NUMBER(8,2)
                 ---------------------------------
                 날짜 저장 
                    DATE => 날짜 / 시간 => java.util.Date : 등록일 , 가입일 , 주문일
                                                           예약일
                    TIMESTAMP => 정밀도 => 로그 , 이벤트발생 
                    
                    regdate DATE 
                    reserve_day DATE 
                    create_at TIMESTAMP 
                    
                    ** SYSDATE => DATE호환 
                 ---------------------------------
                 기타 저장 
                    동영상 , 이미지 , 사진 
                    BLOB : (4GA) : 대용량 바이너리 데이터 저장 
                    BFILE : (4GA) : 외부 파일 참조 
                            => 증명사진, 주요 사진 (설계도)
                            
                    => java.io.InputStream 
                 ---------------------------------
           3) 제약조건 
              PRIMARY KEY : ROW 구분자 / 중복 허용(X) , 반드시 입력값 
              FOREIGN KEY : 다른 테이블 연결 => 참조키
              CHECK : 지정된 데이터만 입력 
              UNIQUE : 후보키 => 중복허용(X) , NULL값 허용 
              NOT NULL : 반드시 입력이 되야 되는 경우 
              DEFAULT : 초기값 
              
     DML : 테이블안에 있는 데이터 제어
           ***INSERT , UPDATE , DELETE 
           1) 형식
              = INSERT : 데이터 저장 
                
                INSERT INTO table명(컬럼명....)
                VALUES(값,값...) => DEFAULT가 있는 경우 
                
                INSERT INTO table명 
                VALUES(값....) => 전체 데이터 첨부 
                
              = UPDATE : 데이터 수정 
                
                UPDATE table명 SET 
                컬럼=값,컬럼=값 ....
                [WHERE 조건]
                
                
              = DELETE : 데이터 삭제 
              
                DELETE FROM table명
                [WHERE 조건]
                
           2) 조건 처리 
     DCL : 데이터베이스 접근 권한 제어 
           GRANT , REVOKE 
           1) 형식
              GRANT CREATE VIEW TO hr => hr  권한 부여 
              REVOKE CREATE VIEW FROM hr => 권한 해제 
     TCL : 일괄처리 = 트랜잭션 
           ***COMMIT , ROLLBACK , SAVEPOINT 
           1) 형식 
              COMMIT / ROLLBACK / SAVEPOINT 
              ** 자바는 AutoCommit 
              ** 트랜잭션 프로그램 
              
     기타 
        ALTER : ADD(추가) , MODIFY(수정) , DROP COLUMN
        DROP : 테이블 자체 삭제 
        TRUNCATE : 테이블안에 데이터를 삭제 
*/
-- 게시판 : CRUD 
-- 1. 테이블 생성 
-- 2. 게시물 등록 
-- 3. 게시물 상세 보기 
-- 4. 게시물 수정 
-- 5. 게시물 삭제 
---------------------------------------------
-- 데이터 추출 : 개념적 설계 
/*
CREATE TABLE board(
   no ,
   name ,
   subject ,
   content ,
   pwd , 
   regdate , 
   hit 
);
*/
-- 데이터형 / 제약조건 => 논리적설계 
CREATE TABLE board(
   no NUMBER,
   name VARCHAR2(51),
   subject VARCHAR2(4000),
   content CLOB,
   pwd VARCHAR2(10), 
   regdate DATE DEFAULT SYSDATE, 
   hit NUMBER DEFAULT 0
);
-- 데이터 추가 
INSERT INTO board(no,name,subject,content,pwd) 
VALUES(1,'홍길동','오라클 CRUD','오라클 CRUD','1234');
-- 전체를 지정하면 => DEFAULT가 적용이 안된다 
INSERT INTO board VALUES(2,'심청이','오라클 CRUD','오라클 CRUD',
'1234',SYSDATE,0);

-- 데이터 수정 
UPDATE board SET
subject='오라클 자바 연동을 위한 CRUD',
content='오라클 자바 연동을 위한 CRUD',
hit=1
WHERE no=1;
-- 게시판 + 댓글 : JOIN 
SELECT * FROM board;

-- 삭제 
DELETE FROM board 
WHERE no IN(1,2);

COMMIT;
/*
    DDL : column단위  => commit (자동) 복구가 어렵다 
          DBA,아키텍쳐 
    DML : row단위 => commit 저장 => 필요시에는 복구가 가능 
          웹 개발자 
*/
SELECT CEIL(COUNT(*)/10) FROM board;

INSERT INTO board(no,name,subject,content,pwd) 
VALUES((SELECT NVL(MAX(no)+1,1) FROM board),'홍길동',
'오라클 CRUD','오라클 CRUD','1234');
commit;

