package com.beiyin.common.calculation;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Random;

/**
 * 金额计算工具类
 * 
 * @author admin
 *
 */
public class AmountUtil {
	/**
	 * 随机获取金额
	 * @param min
	 * @param max
	 * @return
	 */
	public static BigDecimal getRandomMoney(final double min, final double max){
		double result = min + ((max - min) * new Random().nextDouble());
        BigDecimal bg = new BigDecimal(result).setScale(2, RoundingMode.UP);
		return bg;
	}
	/**
	 * 保留2位小数
	 * @param value
	 * @return
	 */
	public static String getStringDouble(String value) {
		return value;
	}
	
}
