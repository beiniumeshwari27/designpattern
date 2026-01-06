package com.codegnan.design.patterns.template;

public class Cricket extends Game {

	@Override
	protected void intializeGame() {
		System.out.println("Setting of cricket fields,and terms");
		
	}

	@Override
	protected void startGame() {
		System.out.println("starting the cricket match."+"toss for choosing batting/fielding");
		
	}

	@Override
	protected void playGame() {
		System.out.println("Playing Cricket."+"batting and fielding and bowling");
		
	}

	@Override
	protected void endGame() {
		System.out.println("Game is over team with most runs wins");
		
	}

}
