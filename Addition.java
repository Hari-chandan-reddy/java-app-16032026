package com.codegnan.javaapp16032026.mathematics;

public class Addition extends Thread {
	@Override
	public void run() {
		try {
			for (int num = 1; num <= 5; num++) {
				System.out.println(add(10, 2));
				
				Thread.sleep(2000);
			}
		} catch(InterruptedException intrpdEx) {
				intrpdEx.printStackTrace();
		}
	}
	
	public int add(int num1, int num2) {
		int result = num1 + num2;
		
		return result;
	}
}

/*
public class Addition extends Thread {
	@Override
	public void run() {
		for (int num = 1; num <= 5; num++) {
			System.out.println(add(10, 2));
		}
	}
	
	public int add(int num1, int num2) {
		int result = num1 + num2;
		
		return result;
	}
}
*/

/*
public class Addition extends Thread {
	@Override
	public void run() {
		try {
			for (int num = 1; num <= 5; num++) {
				System.out.println(add(10, 2));
				
				Thread.sleep(5000);
			}
		} catch(InterruptedException intrpdEx) {
				intrpdEx.printStackTrace();
		}
	}
	
	public int add(int num1, int num2) {
		int result = num1 + num2;
		
		return result;
	}
}
*/

/*
public class Addition extends Thread {
	@Override
	public void run() {
		System.out.println(add(10, 2));
	}
	
	public int add(int num1, int num2) {
		int result = num1 + num2;
		
		return result;
	}
}
*/

/*
public class Addition {

	public int add(int num1, int num2) {
		int result = num1 + num2;
		
		return result;
	}
}
*/