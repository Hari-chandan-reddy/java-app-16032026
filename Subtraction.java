package com.codegnan.javaapp16032026.mathematics;

public class Subtraction extends Thread {
	@Override
	public void run() {
		try {
			for (int num = 1; num <= 7; num++) {
				System.out.println(subtract(10, 2));
				
				Thread.sleep(1000);
			}
		} catch(InterruptedException intrpdEx) {
				intrpdEx.printStackTrace();
		}
	}
	
	public int subtract(int num1, int num2) {
		int result = num1 - num2;
		
		return result;
	}
}

/*
public class Subtraction extends Thread {
	@Override
	public void run() {
		for (int num = 1; num <= 5; num++) {
			System.out.println(subtract(10, 2));
		}
	}
	
	public int subtract(int num1, int num2) {
		int result = num1 - num2;
		
		return result;
	}
}
*/

/*
public class Subtraction extends Thread {
	@Override
	public void run() {
		try {
			for (int num = 1; num <= 5; num++) {
				System.out.println(subtract(10, 2));
				
				Thread.sleep(5000);
			}
		} catch(InterruptedException intrpdEx) {
				intrpdEx.printStackTrace();
		}
	}
	
	public int subtract(int num1, int num2) {
		int result = num1 - num2;
		
		return result;
	}
}
*/

/*
public class Subtraction extends Thread {
	@Override
	public void run() {
		System.out.println(subtract(10, 2));
	}
	
	public int subtract(int num1, int num2) {
		int result = num1 - num2;
		
		return result;
	}
}
*/

/*
public class Subtraction {

	public int subtract(int num1, int num2) {
		int result = num1 - num2;
		
		return result;
	}
}
*/