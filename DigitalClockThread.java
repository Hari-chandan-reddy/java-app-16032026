package com.codegnan.javaapp16032026.clock;

import java.util.Calendar;
import java.util.GregorianCalendar;

public class DigitalClockThread extends Thread{
	@Override
	public void run() {
		try {			
			for(;;) {
				GregorianCalendar gregorianCalendar = new GregorianCalendar();
				
				int hh = gregorianCalendar.get(Calendar.HOUR);
				int mm = gregorianCalendar.get(Calendar.MINUTE);
				int ss = gregorianCalendar.get(Calendar.SECOND);
				int ms = gregorianCalendar.get(Calendar.MILLISECOND);
				
				System.out.println(hh + ":" + mm + ":" + ss + "." + ms);
				
				sleep(1000);
			}
		} catch (InterruptedException interptEx) {
			interptEx.printStackTrace();
		}
	}
}
