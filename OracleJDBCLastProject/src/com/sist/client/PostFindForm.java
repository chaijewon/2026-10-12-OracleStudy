package com.sist.client;
import java.util.*;
import java.util.List;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.table.*;
import com.sist.dao.*;
import com.sist.vo.*;
public class PostFindForm extends JFrame
implements ActionListener
{
    JTextField tf;
    JButton b1,b2;
    JTable table;
    DefaultTableModel model;
    JoinPanel jp;
    public PostFindForm(JoinPanel jp)
    {
    	this.jp=jp;
    	tf=new JTextField(15);
    	b1=new JButton("검색");
    	b2=new JButton("취소");
    	
    	String[] col= {"우편번호","주소"};
    	String[][] row=new String[0][2];
    	
    	model=new DefaultTableModel(row,col) {

			@Override
			public boolean isCellEditable(int row, int column) {
				// TODO Auto-generated method stub
				return false;
			}
    		
    	};
    	table=new JTable(model);
    	JScrollPane js=new JScrollPane(table);
    	
    	JPanel p=new JPanel();
    	p.add(tf);p.add(b1);p.add(b2);
    	
    	add("Center",js);
    	add("North",p);
    	
    	//setVisible(true);
    	setSize(450, 350);
    	
    	b1.addActionListener(this);
    	b2.addActionListener(this);
    	tf.addActionListener(this);
    	
    }
//    public static void main(String[] args) {
//		new PostFindForm(null);
//	}
	@Override
	public void actionPerformed(ActionEvent e) {
		// TODO Auto-generated method stub
		if(e.getSource()==b2)
		{
			setVisible(false);
		}
		else if(e.getSource()==b1||e.getSource()==tf)
		{
			String dong=tf.getText();
			if(dong.trim().length()<1)
			{
				tf.requestFocus();
				return;
			}
			
			MemberDAO dao=MemberDAO.getInstance();
			int count=dao.postFindCount(dong);
			
			if(count==0)
			{
				JOptionPane.showMessageDialog(this, 
						"검색한 결과 없습니다");
				tf.setText("");
				tf.requestFocus();
			}
			else
			{
				// 테이블 지우기
				for(int i=model.getRowCount()-1;i>=0;i--)
				{
					model.removeRow(i);
				}
				
				List<ZipcodeVO> list=dao.postFind(dong);
				for(ZipcodeVO vo:list)
				{
					String[] data={
						vo.getZipcode(),
						vo.getAddress()
					};
					model.addRow(data);
				}
			}
		}
	}
}
