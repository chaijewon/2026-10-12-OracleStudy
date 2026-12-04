package com.sist.client;
import java.awt.CardLayout;
import java.awt.Color;

import javax.swing.*;
public class ControllerPanel extends JPanel{
	HomePanel hp;
	FoodDetailPanel fdp;
	CardLayout card=new CardLayout();
    public ControllerPanel()
    {
    	setLayout(card);
    	hp=new HomePanel(this);
    	add("HOME",hp);
    	fdp=new FoodDetailPanel(this);
    	add("FOODDETAIL",fdp);
    }
    public void cardChange(String type)
    {
    	card.show(this, type);
    }
}
