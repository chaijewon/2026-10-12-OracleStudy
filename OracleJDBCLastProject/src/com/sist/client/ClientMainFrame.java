package com.sist.client;
import java.io.*;
import java.util.*;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
public class ClientMainFrame extends JFrame{
    MenuPanel mp=new MenuPanel();
    ControllerPanel cp=new ControllerPanel(); // 화면 변경 <jsp:include>
    public ClientMainFrame()
    {
    	setLayout(null);// 직접 배치 
    	mp.setBounds(10, 15 , 800, 50);
    	add(mp);
    	cp.setBounds(10, 75 , 820, 570);
    	add(cp);
    	
    	setSize(850, 700);
    	setVisible(true);
    	
    	
    }
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try
		{
			UIManager.setLookAndFeel("com.jtattoo.plaf.mcwin.McWinLookAndFeel");
		}catch(Exception ex) {}
        new ClientMainFrame();
	}

}
