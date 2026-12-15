package com.sist.temp;
import java.util.*;
import com.sist.dao.*;
import com.sist.vo.*;
public class MainClass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        MemberDAO2 dao=MemberDAO2.getInstance();
        int count=dao.memberIdCount("hong");
        System.out.println(count);
	}

}
