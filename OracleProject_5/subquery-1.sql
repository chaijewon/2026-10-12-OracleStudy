-- 11-30 - 서브쿼리 / DDL = 데이터형 / 제약조건 / 명령어 = DML (4장) 
-- DDL : View / Sequence / Index / PL-SQL 
-- 데이터베이스 설계 / 요구사항 / 정규화 
-- 트랜잭션 / 보안 
/*
    서브쿼리 / 개념 / 사용처 / 종류 / 문법 사항 
    1. 개념 
       SQL문장안에 포함되는 다른 SELECT문장 
       => SQL문장으로 원하는 데이터를 조회하기 어려운 경우 
          먼저 필요한 데이터 추출 => 결과를 이용해서 최종 데이터 조회하는 방법 
       => 메인쿼리 : 최종적으로 데이터를 조회하는 SQL 
          서브쿼리 : 메인쿼리에서 사용할 데이터를 먼저 조회하는 SQL문장 
       => MAIN = SubQuery
                  => 필요한 데이터 추출 
                  => Main으로 전송 
                  => Main에 최종 결과 읽기 
       => SQL + SQL => 서버쿼리는 () , SELECT만 사용이 가능 
*/
-- 사원중에 평균 급여보다 적게 받는 사원을 정보 출력 
-- 1. 평균 급여 : 4514000
SELECT ROUND(AVG(sal)) FROM emp;
-- 2. <
SELECT * FROM emp
WHERE sal<4514000;
-- 3. SQL문장 합칠 수 있다 
SELECT * FROM emp
WHERE sal<(SELECT ROUND(AVG(sal)) FROM emp);

/*
    행이 1개 => 단일행 서브쿼리 
    행이 여러개 인 경우 => 다중행 서브쿼리 
                        ---------------
                        1. 전체 적용 
                        2. 한개 적용 
                           => MAX / MIN 
    ------------------------ WHERE 뒤에 조건값으로 사용 (일반 서브쿼리)
    스칼라 서브쿼리 : SELECT뒤에 => 컬럼대신 사용 
                    => 조인 대신 
    인라인뷰 : FROM 뒤에 => 테이블 대신 사용 
                    => 보안 (가상 테이블)
                    
    # 장점은 자바에 속도문제로 많이 사용
            인라인뷰 => 실제 테이블 이용하지 않는다 => 보안 
            가독성이 뛰어나다 
    # 단점 : SQL문장이 길어진다 
    
    사용처 
       평균 비교 / 최대 , 최소 (가격 비교) / 존재 여부 확인 
       조건 검색 (다른 테이블 연결) / 데이터 수정 / 데이터 삭제 / 데이터 추가 
    종류 
     1) 단일행 서브쿼리 
        -> 한개의 결과값 
        -> 연산자 (비교연산자) = , <> , < , > , <= , >=
     2) 다중행 서브쿼리  WHERE sal>()
        -> 결과값이 여러개 
        -> IN 
           ANY 
           SOME 
           ALL
           EXISTS
     3) 다중 열 서브쿼리  => WHERE (deptno,job) 
     4) 상관 서브쿼리 
     5) 스칼라 서브쿼리 
     6) 인라인뷰 
    
*/
-- 1. 전체 사원의 평균 급여보다 높은 급여를 받는 사원을 조회 
/*
    1. 평균 급여 조회 = 서브 쿼리 
       SELECT ROUND(AVG(sal)) FROM emp;
    2. 평균 급여보다 높은 급여의 사원 조회 = 메인 쿼리 
       SELECT * FROM emp
       WHERE sal>(SELECT ROUND(AVG(sal)) FROM emp);
*/
-- 2. 가장 높은 급여를 받는 사원의 이름과 급여 조회
/*
    1. 가장 높은 급여 조회 : 서브쿼리 
       SELECT MAX(sal) FROM emp 
    2. 사원 이름 / 급여 조회 : 메인 쿼리
       SELECT ename,sal 
       FROM emp
       WHERE sal=(SELECT MAX(sal) FROM emp);
*/
-- 3. 가장 낮은 급여를 받는   사원의 이름과 급여 조회
-- ------------ 서브쿼리 -------------------- 메인쿼리 
SELECT ename,sal 
FROM emp
WHERE sal=(SELECT MIN(sal) FROM emp);
-- 4. 김민준 사원보다 급여가 높은 사원을 조회 
--    -----------------   --------------
SELECT *
FROM emp
WHERE sal>(SELECT sal FROM emp WHERE ename='김민준');

-- 5. 박도윤 사원과 같은 직급을 가진 사원 정보 조회 
SELECT * 
FROM emp
WHERE job=(SELECT job FROM emp WHERE ename='박도윤');

-- 6. 개발부에서 근무하는 사원의 정보를 조회 
SELECT * FROM emp;
SELECT * FROM dept;
SELECT *
FROM emp
WHERE deptno=(SELECT deptno FROM dept WHERE dname='개발부');
-- 다른 테이블에서 조건에 맞는 데이터를 추출 
SELECT emp.*,dname
FROM emp,dept 
WHERE emp.deptno=dept.deptno
AND dname='개발부';

-- 7. 서울에서 근무하는 사원의 정보 조회 
SELECT deptno FROM dept WHERE loc='서울';
SELECT * FROM emp WHERE deptno=10;

SELECT * FROM emp 
WHERE deptno=(SELECT deptno FROM dept WHERE loc='서울');

-- SQL(메인쿼리) + SQL(서브쿼리) = SQL => 서브쿼리 
/*
     서브 쿼리 실행 
     결과값을  받아서 
     메인 쿼리를 실행 
     
     한개로 만드는 이유 => 자바에서는 최소한 SQL을 전송 => 속도가 빠르다 
     

*/
-- 8. 커미션을 받는 사원중에 가장 높은 급여를 받는 사원을 조회 
--    --------------------------------       ----------
SELECT MAX(sal) FROM emp WHERE comm IS NOT NULL;
SELECT * FROM emp WHERE sal=7000000;

SELECT * 
FROM emp
WHERE sal=(SELECT MAX(sal) FROM emp WHERE comm IS NOT NULL);
-- 9. 사원수가 가장 많은 부서에 근무하는 사원 조회
-- 부서번호 
SELECT deptno 
FROM (SELECT deptno FROM (SELECT deptno,COUNT(*) cnt 
FROM emp GROUP BY deptno ORDER BY cnt DESC) WHERE rownum=1);
-- 메인 쿼리 전송 => 사원을 조회 
SELECT *
FROM emp
WHERE deptno=(SELECT deptno 
FROM (SELECT deptno FROM (SELECT deptno,COUNT(*) cnt 
FROM emp GROUP BY deptno ORDER BY cnt DESC) WHERE rownum=1));
/*
    단일행 함수
    집계 함수 
    GROUP BY 
    HAVING 
    INNER JOIN 
    OUTER JOIN 
    ------------------- 정리 
    일반 서브쿼리 
    IN/ANY/ALL
    인라인뷰 
    스칼라 서브쿼리 
    ------------------> SELECT 
    
    부서별 평균 급여 => 사원 조회  JOIN + GROUP BY 
    평균 급여보다 높은 사원 조화 => 집계함수 + 서브 쿼리 
*/
-- 10. 영업부의 평균 급여보다 높은 급여를 받는 사원 조회
SELECT deptno
FROM dept
WHERE dname='영업부';

SELECT ROUND(AVG(sal))
FROM emp 
WHERE deptno=(SELECT deptno
              FROM dept
              WHERE dname='영업부');

SELECT *
FROM emp
WHERE sal>(SELECT ROUND(AVG(sal))
           FROM emp 
           WHERE deptno=(SELECT deptno
                         FROM dept
                         WHERE dname='영업부'));
-- 11. 각부서의 최고 급여를 사원 조회
SELECT deptno, MAX(sal)
FROM emp 
GROUP BY deptno;
-- 12. 각부서의 최저 급여를 받는 사원 조회
SELECT deptno, MIN(sal)
FROM emp 
GROUP BY deptno;

-- 13. 전체 평균보다 낮은 급여를 받는 사원중에 입사일이 가장 빠른 사원을 조회
SELECT ROUND(AVG(sal))
FROM emp; 

SELECT MIN(hiredate)
FROM emp;

SELECT *
FROM emp
WHERE sal<(SELECT ROUND(AVG(sal))
           FROM emp)
           AND TO_CHAR(hiredate,'YY/MM/DD')=
              (SELECT TO_CHAR(MIN(hiredate),'YY/MM/DD')
                           FROM emp);
/*
   다중행 서브쿼리 :  여러개 행을 반환하는 서브쿼리 
*/
SELECT COUNT(*),MAX(sal) FROM emp;
SELECT DISTINCT deptno FROM emp;
-- 1. 개발부 / 영업부에서 근무하는 사원 조회 
--    dept ==> emp  ==> deptno
SELECT deptno 
FROM dept 
WHERE dname='개발부' OR dname='영업부';

SELECT *
FROM emp
WHERE deptno IN(SELECT deptno 
                FROM dept 
                WHERE dname IN('개발부','영업부'));
/*
    1. 여러개 데이터값 (컬럼은 한개) => 다중행 서브쿼리 
       = 전체를 적용 IN을 사용한다 
       = 한개 적용 
         ANY() / SOME() 
           > ANY(10,20,30) => 가장 작은 값 => 10
           < ANY(10,20,30) => 가장 큰값 => 30
         ALL() 
           > ALL(10,20,30) => 가장 큰값 => 30
           < ALL(10,20,30) => 가장 작은 값 => 10
         => MAX() / MIN() => 가독성이 좋다 
         EXISTS() : 존재 
    -----------------------------  JOIN 
    JOIN 
      = 테이블 두개 이상에서 데이터를 추출 
                          ------
      = 컬럼명이 동일 / 컬럼명은 다를 수 있다 (값을 값을 가지고 있다)
      = 컬럼명이 동일 => 구분을 한다 
                       테이블명.컬럼 / 별칭.컬럼
      영화 ===== 맛집 
           | 주소 (지역) 
      멜론 ===== 지니 
           | 곡명 / 가수명 
      한쪽에만 존재 ==> Outer JOIN 
      *** 조인 조건 + 다른 조건 = AND 
      *** SELECT에서만 사용이 가능 
    SUBQUERY 
      SQL문장 여러개를 묶어서 한번에 처리 
      
      = 웹 개발자 => 가장 많이 사용되는 SQL 
      = 네트워크 통신 => 전송 1 , 수신 1
      = SELECT , INSERT , UPDATE , DELETE 사용 
      = 종류 
        WHERE 뒤에 ==> 조건에 해당되는 값을 조회  
                       일반 서브쿼리 
                       ------------
                       1) 단일행 서브쿼리 
                       2) 다중행 서브쿼리 
                       3) 다중 컬럼 서브쿼리 
            메인 쿼리 WHERE (서브쿼리)
                           --------
                           | 결과값 가지고 오기 
                           | Main Query에 전송해서 실행 
        SELECT 뒤에 ==> 컬럼 대신 (JOIN 대체) => FUNCTION을 만들어서 처리
                       스칼라 서브 쿼리 
        FROM 뒤에 ==> 테이블 대신 사용 
                     인라인뷰 
                     
        ==> 데이터 + 데이터 = 데이터 (조인)
        ==> SQL  + SQL  = SQL (서브쿼리)
        
        
        book  : 책정보 
           bookid / bookname / publisher / price
        customer : 회원 
           custid / name / address / phone 
        orders 
           orderid / custid / bookid / saleprice / orderdate 
        
        1. 가장 비싼 가격의 책제목  => 170page 
           -------------  -----
*/
-- 가장 비싼 가격 
SELECT MAX(price) FROM book;
SELECT bookname FROM book WHERE price=39000;
-- SQL + SQL 
SELECT bookname FROM book WHERE price=(SELECT MAX(price) FROM book);
-- 다중행 서브 쿼리 
-- IN => 결과값 전체를 대입 
-- 회원 정보 출력 / 구매한 내역이 있는 사람들만 
SELECT * 
FROM customer 
WHERE custid IN(SELECT DISTINCT custid FROM orders);

SELECT * 
FROM customer cs
WHERE EXISTS(SELECT *
             FROM orders os 
             WHERE cs.custid=os.custid);
-- EXISTS 존재 여부 체크 (성능 최적화) =< 조건이 만족 true => 다음 문장을 수행하지 않는다
/*
    다중행 서브쿼리 
      여러행 반환 
      - IN : 결과중에 하나라도 일치 
      - ANY : 하나라도 조건 만족 
      - ALL : 모든 값이 조건 만족 
      - EXISTS : 결과 존재 여부 확인 
      
    ANY / ALL 
        
        > ANY : 최소값 
        < ANY : 최대값 
        > ALL : 최대값
        < ALL : 최소값 
*/
-- 1. 서울 / 부산에서 근무하는 사원을 조회 
--    --------- dept       ----- emp ==> deptno 
SELECT deptno 
FROM dept 
WHERE loc IN('서울','부산');

SELECT *
FROM emp
WHERE deptno IN(10,20);


SELECT *
FROM emp
WHERE deptno IN(SELECT deptno 
                FROM dept 
                WHERE loc IN('서울','부산'));

-- 사원번호가 1001,1005,1010인 사원의 근무지 , 부서명 출력 
SELECT deptno
FROM emp
WHERE empno IN(1001,1005,1010);

SELECT loc,dname
FROM dept 
WHERE deptno IN(SELECT deptno
                FROM emp
                WHERE empno IN(1001,1005,1010));
-- 1. 10번 부서 사원들의 급여보다 많이 받는 사원
SELECT sal 
FROM emp
WHERE deptno=10;

-- > ANY(10,20,30,40...) => 10 : MIN
SELECT * 
FROM emp
WHERE sal>SOME(SELECT sal 
          FROM emp
          WHERE deptno=10);
SELECT * 
FROM emp
WHERE sal>(SELECT MIN(sal) 
          FROM emp
          WHERE deptno=10);
-- < ANY(10,20,30,...) => 30 : MAX 
SELECT * 
FROM emp
WHERE sal<SOME(SELECT sal 
          FROM emp
          WHERE deptno=10);
SELECT * 
FROM emp
WHERE sal<(SELECT MAX(sal) 
          FROM emp
          WHERE deptno=10);
/*
    10번 부서 사원들의 급여 조화 
    전체 사원의 급여 비교 
    10번 부사 사원들의 급여중에 하나보다 많이 받으면 조회한다 
    
    10번부서 
    1000
    2000
    3000  => > ANY(1000,2000,3000) => 1000
             < ANY(1000,2000,3000) => 3000
             => SOME
*/
-- 10번 부서 모든 사원의 급여보다 많이 받는 사원
SELECT sal 
FROM emp 
WHERE deptno=10;

-- > ALL(10,20,30) => 30 : 최대값 
SELECT * 
FROM emp 
WHERE sal > ALL(SELECT sal 
                FROM emp 
                WHERE deptno=10);
-- < ALL(10,20,30) : 10 적용 
SELECT * 
FROM emp 
WHERE sal <= ALL(SELECT sal 
                FROM emp 
                WHERE deptno=10);
-- IN 전체 / ANY , ALL => 한개만 적용 
--          MAX / MIN
SELECT * 
FROM dept 
WHERE deptno=ANY(SELECT MAX(DISTINCT deptno) FROM dept);
/*
    IN / EXISTS / NOT EXISTS
    SELECT 컬럼명 
    FROM 테이블명 
    WHERE EXISTS(
      SELECT 1
      FROM 테이블명 
      WHERE 조건 
    )   
    SELECT 1 : 실제 조회 컬럼은 중요하지 않는다 / 확인    
*/
-- 1. 사원이 한명이라도 존재하는 부서 조회 
SELECT * 
FROM dept d
WHERE EXISTS(
     SELECT 1
     FROM emp e
     WHERE e.deptno=d.deptno
);

-- 2. 사원이 한명도 없는 부서 조회 
SELECT * 
FROM dept d
WHERE NOT EXISTS(
     SELECT 1
     FROM emp e
     WHERE e.deptno=d.deptno
);
/*
    IN            /                        EXISTS
    값이 목록에 포함되는지               조건에 맞는 행이 존재하는지
    값 중심                            존재 여부 중심
    서브쿼리 결과값과 비교               메인 쿼리행과 연관된 존재 여부 확인 
*/
-- 사원이 존재하는 부서에 속한 사원 조회
 SELECT ename,deptno,sal
 FROM emp e
 WHERE EXISTS(
    SELECT 1
    FROM dept d
    WHERE d.deptno=e.deptno
 );
 
 -- 같은 부서에 사원이 2명 이성 존재하는 부서조회 
 SELECT * 
 FROM dept d
 WHERE EXISTS(
    SELECT 1
    FROM emp e
    WHERE e.deptno=d.deptno
    GROUP BY e.deptno 
    HAVING COUNT(*)>=13
 );
 /*
               메인 쿼리 
            dept테이블의 부서번호 조회 
                 |
               서브쿼리 
            emp테이블에서 같은 부서번호 검색 
                  |
       ---------------------------------
       |                               |
    EXISTS                         NOT EXISTS
    존재                             비존재 
    해당 부서 조회                    해당부서조회 
 */
