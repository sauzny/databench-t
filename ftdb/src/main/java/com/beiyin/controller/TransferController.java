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
import com.beiyin.service.impl.TransferServiceImpl;

@RestController
public class TransferController {

    private final Logger logger = LoggerFactory.getLogger(TransferController.class); 

    @Autowired
    private ConfigureService configureService;
    
    
    @RequestMapping("/transfer")
    public String transfer(){
    	String datacnfg_id = "1";//数据编号
    	String trancfg_testid = "1";//测试编号
    	DataConfig df = configureService.readDataConfig(datacnfg_id);
    	Trancfg tf = configureService.readTranConfig(trancfg_testid,TrancfgConstant.TRANCFG_ACCOUNTS_TRANSFER);
       	Integer procnum = tf.getTrancfg_procnum();//实例数
       	Integer runnum = tf.getTrancfg_runnum();//运行次数/实例
        ExecutorService executor = Executors.newFixedThreadPool(procnum);
        for (int i = 0; i < procnum; i++) {
        	TransferServiceImpl transferService = SpringContextUtils.getBean(TransferServiceImpl.class);
        	transferService.setDatacfg_accnum(df.getDatacfg_accnum());
        	transferService.setTf(tf);
        	transferService.setNum(runnum/procnum);
            executor.submit(transferService);
		}
        //关闭线程池
        executor.shutdown();
        try {
            executor.awaitTermination(Long.MAX_VALUE, TimeUnit.NANOSECONDS);
        } catch (InterruptedException e) {
            logger.error(" TransferController transfer thread InterruptedException {} ", e);
        }
        return "转帐测试结束";
    }

}
