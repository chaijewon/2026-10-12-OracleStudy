-- 실습 
-- Book에서 처리 
/*
    1. 전체 데이터 읽기 => 페이지 기법 
    -> PROCEDURE 
    2. JOIN 대신 함수
    -> FUNCTION 
    3. 상세보기 / 추가 / 수정 / 삭제 
    -> PROCEDURE 
*/
DESC orders;
SELECT orderid,name,bookname,saleprice,orderdate
FROM orders o JOIN customer c
ON o.custid=c.custid
JOIN book b
ON o.bookid=b.bookid;

SELECT orderid,
       (SELECT name FROM customer WHERE custid=o.custid) as name,
       (SELECT bookname FROM book WHERE bookid=o.bookid) as bookname,
       saleprice,orderdate
FROM orders o;

-- 복잡한 쿼리 => 단순하게 => FUNCTION : 서브쿼리 , 조인 
CREATE OR REPLACE FUNCTION getName(pCustid customer.custid%TYPE)
RETURN VARCHAR2
IS
  v_name customer.name%TYPE;
BEGIN 
  SELECT name INTO v_name
  FROM customer
  WHERE custid=pCustid;
  
  RETURN v_name;
END;
/
       
SELECT orderid,
       getName(custid) as name,
       getBookName(bookid) as bookname,
       saleprice,orderdate
FROM orders o;

CREATE OR REPLACE FUNCTION getBookName(pBookId book.bookid%TYPE)
RETURN VARCHAR2
IS
  v_name book.bookname%TYPE;
BEGIN
  SELECT bookname INTO v_name
  FROM book
  WHERE bookid=pBookId;
  
  return v_name;
END;
/

-- PROCEDURE 
-- CURSOR => ResultSet = OUT 밖으로 보내는 변수 => 포인터 변수 
-- int* p => &p => 값 대입 => 메모리 주소에 값을 대입 
-- 프로시저는 리턴형이 없다 => 값 대입 (IN), 값 추출(OUT) 
--         IN는 생략이 가능 
CREATE OR REPLACE PROCEDURE customerSelect(
  pStart NUMBER,
  pResult OUT SYS_REFCURSOR,
  pTotal OUT NUMBER
)
IS
BEGIN
  OPEN pResult FOR
    SELECT custid,name,address,phone 
    FROM customer 
    ORDER BY custid ASC
    OFFSET pStart ROWS FETCH NEXT 10 ROWS ONLY;
    
  SELECT CEIL(COUNT(*)/10) INTO pTotal
  FROM customer;
END;
/ 

CREATE OR REPLACE PROCEDURE customerFind(
  pFd VARCHAR2,
  pResult OUT SYS_REFCURSOR
)
IS
BEGIN
  OPEN pResult FOR
    SELECT custid,name,address,phone
    FROM customer 
    WHERE name LIKE '%'||pFd||'%';
END;
/
