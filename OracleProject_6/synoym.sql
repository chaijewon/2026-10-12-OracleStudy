-- 오라클 객체 : TABLE / VIEW / SEQUENCE / SYNONYM / INDEX : 4장 
/*
    오라클 프로그램 : PL/SQL (FUNCTION , PROCEDURE , TRIGGER) : 5장
    -------------------------------------------------------------
    DBA 담당 => 직접 처리 
    데이터베이스 설계 6장 ~ 7장 
      = 요구사항분석 
      = ER-MODEL 
      = 키의 종류 
      = 정규화 
    트랜잭션 8장 
    보안, 복구  9장 
    
    BACK단 / VIEW단 / DB단
      |       |
      ---------
        | FULL STACK 
        | => 면접자가 AI 
    SYNONYM : 테이블에 별칭을 부여 => 공통 (보안) => 프로젝트에서는 사용하지 않을 예정 
    ------- 실무에서 사용할 가능이 있다 (동의어) 
    ------- 테이블명이 긴 경우 / 보안 
    ------- hr(사용자 계정) => 권한이 없다 
    = PRIVATE SYNONYM : 개인 동의어 / 생성한 사용자만 
    = PUBLIC SYNONYM : 공통 동의어 모든 사용자가 사용이 가능 
    
    CREATE SYNONYM / DROP SYNONYM => PRIVATE
    CREATE PUBLIC SYNONYM  / DROP PUBLIC SYNONYM
*/
-- 공용
CREATE PUBLIC SYNONYM myEmp
FOR hr.emp;

SELECT * FROM myEmp;

DROP PUBLIC SYNONYM myEmp;
-- private => 개인용 
CREATE SYNONYM myEmp2
FOR hr.emp;

select * from myemp2;
DROP SYNONYM myEmp2;

SELECT *
FROM all_synonyms;

-- 테이블 별칭 => SYNONYM
/*
    CREATE SYNONYM : 개인 동의어 
    CREATE PUBLIC SYNONYM :공통 동의어 
    CREATE OR REPLACE SYNONYM : 수정 
    DROP SYNONYM : 개인 동의어 삭제
    DROP PUBLIC SYNONYM : 공통 동의어 삭제 
    GRANT CREATE SYNONYM : 개인 동의어 권한 부여 
    GRANT CREATE PUBLIC SYNONYM 공통 동의어 권한 부여 
    USER_SYNONYMS PRIVATE 동의어(개인 동의어)
    ALL_SYNONYMS : 접속 가능한 동의어 확인 
    
    VIEW    => 가상 테이블 (저장 SQL) => 재사용 
    SEQUENCE => 자동 증가번호 
    SYNONYM => 테이블에 대한 별칭 
    
    --------------------------------
    TABLE / VIEW / SEQUENCE / INDEX 
    PL/SQL => 사용법 / 만드는 방법 => PROCEDURE => TRIGGER
*/





