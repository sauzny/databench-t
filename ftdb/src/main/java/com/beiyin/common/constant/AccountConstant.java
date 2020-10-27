package com.beiyin.common.constant;

import java.math.BigDecimal;

/**
 * 账户配置常量
 * @author admin
 *
 */
public class AccountConstant {
	/**
	 * 账户正常
	 */
	public static final String ACCOUNT_NORMAL = "0";
	/**
	 * 已销户
	 */
	public static final String ACCOUNT_SALES = "1";
	/**
	 * 只进不出
	 */
	public static final String ACCOUNT_ONLYIN = "2";
	/**
	 * 只出不进
	 */
	public static final String ACCOUNT_ONLYOUT = "3";
	/**
	 * 不进不出
	 */
	public static final String ACCOUNT_NOINOUT = "4";
	/**
	 * 交易方向-借方
	 */
	public static final String TRANLIST_D = "D";
	/**
	 * 交易方向-贷方
	 */
	public static final String TRANLIST_C = "C";
	/**
	 * 交易成功
	 */
	public static final String ACCOUNT_TRAN_SUCCESS = "1";
	
	/**
	 * 交易失败
	 */
	public static final String ACCOUNT_TRAN_FAILURE = "0";

	
	public static final double ACCOUNT_DEFAULT_MONERY = 10000.00;

	
	public static final BigDecimal ACCOUNT_BIGDECIMAL_MONERY = BigDecimal.valueOf(88888888.88);
	
	public static final int ACCOUNT_SEQ_FAILURE = -1;
	/**
	 * 默认原子性，一致性，测试账户数
	 */
	public static final int ACCOUNT_DEFAULT_NUM = 10000;

}
