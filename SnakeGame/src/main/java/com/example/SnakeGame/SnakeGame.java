package com.example.SnakeGame;

import javax.swing.JFrame;

public class SnakeGame extends JFrame{
	
	SnakeGame() {
		super("Snake Game");
		add(new Board());
		pack();
		setLocationRelativeTo(null);
		setSize(300, 300);
		setVisible(true);
	}
	
    public static void main( String[] args )
    {
        new SnakeGame();
        System.out.print("Snake Game");
    }

}
