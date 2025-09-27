package com.crm.vtiger.Genericlibrary;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Random;

public class JavaUtility {
	
	public String getdateandTime(String pattern) {
		Calendar cal = Calendar.getInstance();
		Date date = cal.getTime();
		SimpleDateFormat sdf = new SimpleDateFormat(pattern);
		String value = sdf.format(date);
		return value;
	}
	public int getRandom(int num) {
		Random ran = new Random();
		int value = ran.nextInt(num);
		return value;
	}
}
