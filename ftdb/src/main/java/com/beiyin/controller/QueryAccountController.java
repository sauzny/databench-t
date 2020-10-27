package com.beiyin.controller;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.beiyin.common.constant.TrancfgConstant;
import com.beiyin.common.context.SpringContextUtils;
import com.beiyin.pojo.DataConfig;
import com.beiyin.pojo.Trancfg;
import com.beiyin.service.ConfigureService;
import com.beiyin.service.impl.QueryAccountServiceImpl;

@RestController
public class QueryAccountController {

    private final Logger logger = LoggerFactory.getLogger(QueryAccountController.class); 

    @Autowired
    private ConfigureService configureService;
    
    @RequestMapping("/queryAccount")
    public String queryAccount(){
    	String datacnfg_id = "1";//数据编号
    	String trancfg_testid = "1";//测试编号
    	DataConfig df = configureService.readDataConfig(datacnfg_id);
    	Trancfg tf = configureService.readTranConfig(trancfg_testid,TrancfgConstant.TRANCFG_ACCOUNTS_QUERY);
       	Integer procnum = tf.getTrancfg_procnum();//实例数
       	Integer runnum = tf.getTrancfg_runnum();//运行次数/实例
        ExecutorService executor = Executors.newFixedThreadPool(procnum);
        for (int i = 0; i < procnum; i++) {
        	QueryAccountServiceImpl queryAccountServiceImpl = SpringContextUtils.getBean(QueryAccountServiceImpl.class);
        	queryAccountServiceImpl.setDatacfg_accnum(df.getDatacfg_accnum());
        	queryAccountServiceImpl.setNum(runnum/procnum);
            executor.submit(queryAccountServiceImpl);
		}
        //关闭线程池
        executor.shutdown();
        try {
            executor.awaitTermination(Long.MAX_VALUE, TimeUnit.NANOSECONDS);
        } catch (InterruptedException e) {
            logger.error(" QueryAccountController queryAccount thread InterruptedException {} ", e);
        }
        return "账户查询测试结束";
    }
}
