/*
    recipe
    private int no;
    private String title;
    private String poster;
    private String chef;
    private String link;
    private int hit;
    
    chef 
    private String poster;
    private String chef;
    private String mem_cont1;
    private String mem_cont3;
    private String mem_cont7;
    private String mem_cont2;
*/
CREATE TABLE recipe(
   no NUMBER PRIMARY KEY,
   title VARCHAR2(2000),
   poster VARCHAR2(300),
   chef VARCHAR2(1000),
   link VARCHAR2(200),
   hit NUMBER DEFAULT 0
);
CREATE TABLE chef(
   no NUMBER PRIMARY KEY,
   chef VARCHAR2(1000),
   poster VARCHAR2(300),
   mem_cont1 VARCHAR2(20),
   mem_cont3 VARCHAR2(20),
   mem_cont7 VARCHAR2(20),
   mem_cont2 VARCHAR2(20) 
);
drop SEQUENCE recipe_no_seq;
CREATE SEQUENCE recipe_no_seq
START WITH 1
INCREMENT BY 1
NOCACHE
NOCYCLE;

CREATE SEQUENCE chef_no_seq
START WITH 1
INCREMENT BY 1
NOCACHE
NOCYCLE;

select * from recipe;
TRUNCATE table recipe;