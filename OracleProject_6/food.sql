/*
    NO         NOT NULL NUMBER        
    NAME       NOT NULL VARCHAR2(100) 
    TYPE       NOT NULL VARCHAR2(200) 
    PHONE      NOT NULL VARCHAR2(20)  
    ADDRESS    NOT NULL VARCHAR2(500) 
    PRICE               VARCHAR2(30)  
    SCORE               NUMBER(2,1)   
    THEME      NOT NULL CLOB          
    TIME                VARCHAR2(50)  
    RESERVE             VARCHAR2(100) 
    PARKING    NOT NULL VARCHAR2(100) 
    CONTENT    NOT NULL CLOB          
    POSTER     NOT NULL VARCHAR2(260) 
    IMAGES              CLOB             
    HIT                 NUMBER     
*/
DROP TABLE food;
CREATE TABLE food (
    no       NUMBER PRIMARY KEY,
    name     VARCHAR2(100) NOT NULL,
    type     VARCHAR2(200) NOT NULL,
    phone    VARCHAR2(20) NOT NULL,
    address  VARCHAR2(500) NOT NULL,
    price    VARCHAR2(30),
    score    NUMBER(2,1),
    theme    CLOB NOT NULL,
    time     VARCHAR2(50),
    reserve  VARCHAR2(100),
    parking  VARCHAR2(100) NOT NULL,
    content  CLOB NOT NULL,
    poster   VARCHAR2(260) NOT NULL,
    hit      NUMBER DEFAULT 0
);
CREATE SEQUENCE food_no_seq
START WITH 1
INCREMENT BY 1
NOCACHE
NOCYCLE;

select count(*) from food;