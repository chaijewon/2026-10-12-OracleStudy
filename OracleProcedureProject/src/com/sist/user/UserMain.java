package com.sist.user;
import java.util.*;
import com.sist.dao.*;
import com.sist.vo.*;
public class UserMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        Scanner scan=new Scanner(System.in);
        //System.out.print("페이지 입력(1~10):");
        //int page=scan.nextInt();
        System.out.print("이름 입력:");
        String name=scan.next();
        CustomerDAO dao=new CustomerDAO();
        //List<CustomerVO> list=dao.customerAllData(page);
        List<CustomerVO> list=dao.customerFind(name);
        for(CustomerVO vo:list)
        {
        	System.out.println(vo.getCustid()+" "
        			+vo.getName()+" "
        			+vo.getAddress()+" "
        			+vo.getPhone());
        }
	}

}
