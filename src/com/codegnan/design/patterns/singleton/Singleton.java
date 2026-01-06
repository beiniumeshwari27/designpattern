package com.codegnan.design.patterns.singleton;

public class Singleton {
	private static Singleton instance;
	private Singleton() {
		System.out.println("Initializing the singleton instance");
	}
	public static Singleton getInstance() {
		if(instance==null) {
			instance=new Singleton();
			System.out.println("Creating anew Single instance");
			
		}
		return instance;
	}
	
	

}
