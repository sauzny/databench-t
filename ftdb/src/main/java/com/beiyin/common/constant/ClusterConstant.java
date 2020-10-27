package com.beiyin.common.constant;

/**
 * 账户配置常量
 * @author admin
 *
 */
public class ClusterConstant {
	/**
	 * 集群主节点
	 */
	public static final String CLUSTER_MASTER = "master";
	/**
	 * 集群子节点
	 */
	public static final String CLUSTER_SLAVE = "slave";
	/**
	 * slave已经启动
	 */
	public static final String SLAVE_SUCCESS = "1";
	/**
	 * slave未启动
	 */
	public static final String SLAVE_FAILURE = "0";
	/**
	 * slave业务运行中
	 */
	public static final String SLAVE_RUN = "1";
	/**
	 * slave业务为停止
	 */
	public static final String SLAVE_STOP = "0";
	
	

}
