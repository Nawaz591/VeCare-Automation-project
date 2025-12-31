package com.crm.Vecare.genericLibrary;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Random;

public class JavaUtility {
	public int GenerateRandom() {
		Random r = new Random();
		int value = r.nextInt(50);
		return value;
	}
	
	public String getCalender(String pattern) {
		Calendar cal = Calendar.getInstance();
		Date d = cal.getTime();
		SimpleDateFormat sdf = new SimpleDateFormat(pattern);
		String value = sdf.format(d);
		return value;
		
	}
}
