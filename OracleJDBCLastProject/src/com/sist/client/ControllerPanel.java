package com.sist.client;
import java.awt.CardLayout;
import java.awt.Color;

import javax.swing.*;
public class ControllerPanel extends JPanel{
	HomePanel hp;
	FoodDetailPanel fdp;
	FoodFindPanel ffp;
	CardLayout card=new CardLayout();
    public ControllerPanel()
    {
    	setLayout(card);
    	hp=new HomePanel(this);
    	add("HOME",hp);
    	
    	fdp=new FoodDetailPanel(this);
    	add("FOODDETAIL",fdp);
    	
    	ffp=new FoodFindPanel(this);
    	add("FOODFIND",ffp);
    }
    public void cardChange(String type)
    {
    	card.show(this, type);
    }
}
