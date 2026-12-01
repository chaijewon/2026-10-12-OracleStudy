package com.sist.board;
import java.util.*;
import java.util.List;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

import com.sist.dao.BoardDAO;
import com.sist.dao.BoardVO;
// JFrame / JButton => HTML 
public class BoardMain extends JFrame
implements ActionListener // JavaScript 
{
    BoardList bList=new BoardList();
    BoardInsert bInsert=new BoardInsert();
    BoardDetail bDetail=new BoardDetail();
    BoardUpdate bUpdate=new BoardUpdate();
    BoardDelete bDelete=new BoardDelete();
    
    CardLayout card=new CardLayout();
    
    // 페이지 
    int curpage=1;
    int totalpage=0;
    
    public BoardMain()
    {
    	setLayout(card);
    	add("LIST",bList);
    	add("INSERT",bInsert);
    	add("DETAIL",bDetail);
    	add("UPDATE",bUpdate);
    	add("DELETE",bDelete);
    	
    	listPrint();
    	
    	setSize(800, 640);
    	setVisible(true);
    	setDefaultCloseOperation(EXIT_ON_CLOSE);
    	
    	bList.prevBtn.addActionListener(this);
    	bList.nextBtn.addActionListener(this);
    	bList.inBtn.addActionListener(this);
    	
    	bInsert.b2.addActionListener(this);//취소 
    	
    }
    public void listPrint()
    {
    	BoardDAO dao=BoardDAO.getIntance();
    	// 테이블에서 데이터를 전체 삭제 
    	for(int i=bList.model.getRowCount()-1;i>=0;i--)
    	{
    		bList.model.removeRow(i);
    	}
    	
    	List<BoardVO> list=dao.boardList(curpage);
    	totalpage=dao.boardTotalPage();
    	
    	for(BoardVO vo:list)
    	{
    		String[] data={
    			String.valueOf(vo.getNo()),
    			vo.getSubject(),
    			vo.getName(),
    			vo.getRegdate().toString(),
    			String.valueOf(vo.getHit())
    		};
    		bList.model.addRow(data);
    	}
    	
    	bList.pageLa.setText(curpage + " page / "+totalpage+" pages");
    	
    }
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try
		{
			UIManager.setLookAndFeel("com.jtattoo.plaf.mcwin.McWinLookAndFeel");
		}catch(Exception ex) {}
        new BoardMain();
	}
	@Override
	public void actionPerformed(ActionEvent e) {
		// TODO Auto-generated method stub
		if(e.getSource()==bList.prevBtn) // 이전 
		{
			if(curpage>1)
			{
				curpage--;
				listPrint();
			}
		}
		//<button>다음</button> => JavaScript
		else if(e.getSource()==bList.nextBtn) // 다음 
		{
			if(curpage<totalpage)
			{
				curpage++;
				listPrint();
			}
		}
		// <a href="insert.jsp">글쓰기</a>
		else if(e.getSource()==bList.inBtn)
		{
			card.show(getContentPane(),"INSERT");
		}
		
		// 글쓰기 취소 
		// <button onclick="javascript:history.back()">취소</button>
		else if(e.getSource()==bInsert.b2)
		{
			card.show(getContentPane(),"LIST");
		}
		
		// 글쓰기
	}

}
