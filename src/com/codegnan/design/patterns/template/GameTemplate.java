package com.codegnan.design.patterns.template;

public class GameTemplate {

	public static void main(String[] args) {
		Game cricket=new Cricket();
		cricket.play();
		Game ball=new Vollyball();
		ball.play();
	}

}
