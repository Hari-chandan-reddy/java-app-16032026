package com.codegnan.javaapp16032026.mathematics;

public class Division extends Thread {
	@Override
	public void run() {
		try {
			for (int num = 1; num <= 3; num++) {
				System.out.println(divide(10, 2));
				
				Thread.sleep(5000);
			}
		} catch(InterruptedException intrpdEx) {
				intrpdEx.printStackTrace();
		}
	}
	
	public int divide(int num1, int num2) {
		int result = num1 / num2;
		
		return result;
	}
}

/*
public class Division extends Thread {
	@Override
	public void run() {
		for (int num = 1; num <= 5; num++) {
			System.out.println(divide(10, 2));
		}
	}
	
	public int divide(int num1, int num2) {
		int result = num1 / num2;
		
		return result;
	}
}
*/

/*
public class Division extends Thread {
	@Override
	public void run() {
		try {
			for (int num = 1; num <= 5; num++) {
				System.out.println(divide(10, 2));
				
				Thread.sleep(5000);
			}
		} catch(InterruptedException intrpdEx) {
				intrpdEx.printStackTrace();
		}
	}
	
	public int divide(int num1, int num2) {
		int result = num1 / num2;
		
		return result;
	}
}
*/

/*
public class Division extends Thread {
	@Override
	public void run() {
		System.out.println(divide(10, 2));
	}
	
	public int divide(int num1, int num2) {
		int result = num1 / num2;
		
		return result;
	}
}
*/

/*
public class Division {

	public int divide(int num1, int num2) {
		int result = num1 + num2;
		
		return result;
	}
}
*/