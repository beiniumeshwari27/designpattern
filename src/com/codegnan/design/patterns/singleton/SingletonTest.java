package com.codegnan.design.patterns.singleton;

public class SingletonTest {

	public static void main(String[] args) {
		Singleton singleton1=Singleton.getInstance();
		Singleton singleton2=Singleton.getInstance();
		if(singleton1==singleton2) {
			System.out.println("Both instance are same");
			
		}else {
			System.out.println("different instances");
		}

	}

}
