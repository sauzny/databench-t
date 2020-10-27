package com.beiyin.common.util;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.UUID;

/**
 * 常用工具类
 */
public class CommUtil {
	
    public static final String DATE_TIME_FORMAT_YYYY_MM_DD_HH_MI_SS = "yyyy-MM-dd HH:mm:ss";  

	public static String getRandomUUID(){
		return UUID.randomUUID().toString().replace("-","");
	}


    public static String getNowTime() {
    	SimpleDateFormat sdf = new SimpleDateFormat(DATE_TIME_FORMAT_YYYY_MM_DD_HH_MI_SS); //制定输出格式
		Date d = new Date();
		String str = sdf.format(d); //将日期转换为字符串且格式按照之前制定的
		return str;
    }
    
}
