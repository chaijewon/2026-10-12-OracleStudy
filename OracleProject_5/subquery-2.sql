-- 스칼라 서브쿼리 / 인라인뷰 
/*
     IN / EXISTS 
     스칼라 서브쿼리 : JOIN 대체 => 컬럼값을 구해 오는 경우  
     SELECT (SELECT ~) as 별칭 ..... 
             ---------- 반드시 한개 결과값만 
     FROM table_name
     인라인뷰 : 보안 => 테이블 대신 사용 
     SELECT ~
     FROM (SELECT~) : 페이징 => OFFSET 
*/
SELECT empno , ename , job, dname, loc 
FROM emp JOIN dept 
ON emp.deptno=dept.deptno;
-- FUNCTION을 이용해서 처리하면 아주 간단하다 
SELECT empno,ename,job , 
       (SELECT dname FROM dept WHERE emp.deptno=dept.deptno) as dname,
       (SELECT loc FROM dept WHERE emp.deptno=dept.deptno) as loc
FROM emp;
-- 사원의 이름 / 해당 사원이 근무하는 부서의 인원수 조회
SELECT ename,deptno,
       (SELECT COUNT(*) FROM emp e2
        WHERE e2.deptno=e1.deptno) as count
FROM emp e1;
-- 사원이름 급여 / 전체 사원 평균 급여 
SELECT ename,sal, 
       (SELECT ROUND(AVG(sal)) FROM emp) as avg
FROM emp;
-- 가격 비교 / 평균과 비교 ... => 결과값이 1개인 경우 , JOIN 많거나 

-- 인라인뷰 => 테이블을 대신 처리 
-- 급여가 많은 사원 순으로 5명만 추출 
SELECT ename,sal,rownum
FROM (SELECT ename,sal FROM emp ORDER BY sal DESC)
WHERE rownum<=5;
/*
    조인 / 서브쿼리 
    조인 => 데이터 연결 
           주문+회원+상품정보 / 누락 데이터 / 상세 이력 조회
           INNER JOIN (EQUI_JOIN)/Left Outer JOIN
    서브쿼리 => SQL 연결 
            평균 / 최대 / 최소 / 필터링 
            집계후에 재가공 / 존재 여부 확인 
            인라인뷰 / 스칼라 서브쿼리 
            -------   ------------- 컬럼 대신 사용 
            테이블 대신 사용 
            일반 서브쿼리 : 조건 값을 1차 가공 
    1. 단순 결합 : JOIN우선 
    2. 단계별 집계 인라인뷰 
    3. 순위 누적 계산 => 서브쿼리 
       # 여러 테이블의 컬럼을 이용한다 (JOIN) 
         먼저 집계 => 다시 가공 => 서브쿼리 
         
    ** rownum 
       오라클에서 조회된 결과를 순서대로 번호 부여하는 가상 컬럼 
       1) 1번 순차적으로 번호가 부여 
       2) 실제 테이블에 저장된 컬럼은 아니다 
       3) 오라클에서 임시로 생성 
       4) 인라인 뷰를 이용해서 변경이 가능 
       => 상위 5개 데이터 조회 => Top-N
       => 구매를 가장 많이 한 고객 
       => 조회수가 많은 상품 
       => 인기 순위 출력 
       => 페이징 => OFFSET 
       
       [주의 사항]
       1. ORDER BY 보다 먼저 ROWNUM 적용 
       2. 정렬후에 상위 N개 => 인라인 뷰 이용해서 ROWNUM 순서 변경 
       3. Top-N => 처음 ~ 몇개 (중간에 데이터 추출은 불가능)
          rownum BETWEEN 11 AND 20 => 불가능 
        [실무]
        1. 단순 데이터 갯수 제한 
        2. 순위 , 그룹별 순위 
        3. 페이징 => 최근에는 OFFSET / FETCH 
*/
