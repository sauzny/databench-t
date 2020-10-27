package com.beiyin.common.util;

import com.alibaba.fastjson.JSON;
import com.beiyin.common.fastjson.JsonResult;

public class DependenceUtil {
	
	public static String responseResult(int code,String message,String data){
		return JSON.toJSONString(new JsonResult(code,message,data));
	}

}
