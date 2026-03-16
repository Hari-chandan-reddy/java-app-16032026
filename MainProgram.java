package com.codegnan.javaapp16032026.program;

import com.codegnan.javaapp16032026.clock.DigitalClockThread;
import com.codegnan.javaapp16032026.mathematics.Addition;
import com.codegnan.javaapp16032026.mathematics.Division;
import com.codegnan.javaapp16032026.mathematics.Multiplication;
import com.codegnan.javaapp16032026.mathematics.Subtraction;

public class MainProgram {

	public static void main(String[] args) {
		DigitalClockThread digitalClockThread = new DigitalClockThread();
		Addition addition = new Addition();
		Division division = new Division();
		Subtraction subtraction = new Subtraction();
		Multiplication multiplication = new Multiplication();
		
		digitalClockThread.start();
		addition.start();
		division.start();
		subtraction.start();
		multiplication.start();
		
		/*
		Addition addition = new Addition();
		Division division = new Division();
		Subtraction subtraction = new Subtraction();
		Multiplication multiplication = new Multiplication();
		
		System.out.println(addition.add(10, 2));
		System.out.println(division.divide(10, 2));
		System.out.println(subtraction.subtract(10, 2));
		System.out.println(multiplication.multiply(10, 2));
		*/
	}

}
