package com.codegnan.design.patterns.template;

public abstract class Game {
	public final void play() {
		intializeGame();
		startGame();
		playGame();
		endGame();
		
	}
	protected abstract void intializeGame();
	
	protected abstract void startGame();
	
	protected abstract void playGame();
	
	protected abstract void endGame();
	

}
