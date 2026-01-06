package com.codegnan.design.patterns.template;

public class Vollyball extends Game {

	@Override
	protected void intializeGame() {
		System.out.println("Setting up vollyball field and terms");
		
		
	}

	@Override
	protected void startGame() {
		System.out.println("Starting the vollyball match.serve to begin");
		
	}

	@Override
	protected void playGame() {
		System.out.println("playing vollyball");
		
	}

	@Override
	protected void endGame() {
		System.out.println("game is over team with most points wins");
		
	}

}
