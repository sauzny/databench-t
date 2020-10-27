package com.beiyin.controller;

import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;

import com.beiyin.common.context.SpringContextUtils;
import com.beiyin.common.fastjson.JsonResult;
import com.beiyin.common.util.CommUtil;
import com.beiyin.service.impl.SlaveNodeServiceImpl;

@Controller
public class SlaveNodeController {

    private final Logger logger = LoggerFactory.getLogger(SlaveNodeController.class); 

    
    @RequestMapping(value = {"/begin"}, method = RequestMethod.POST)
    @ResponseBody
    public JsonResult begin(@RequestBody Map<String, String> param){
    	String datacfg_id = param.get("datacfg_id");
    	String process_id = param.get("process_id");
    	String trancfg_testid = param.get("trancfg_testid");
    	String cluster_id = param.get("cluster_id");
    	logger.info(" SlaveNodeController begin datacfg_id {} trancfg_testid {} process_id {} ",datacfg_id,trancfg_testid,process_id);
    	SlaveNodeServiceImpl slaveNodeServiceImpl = SpringContextUtils.getBean(SlaveNodeServiceImpl.class);
    	slaveNodeServiceImpl.setDatacfg_id(datacfg_id);
    	slaveNodeServiceImpl.setTrancfg_testid(trancfg_testid);
    	slaveNodeServiceImpl.setProcess_id(process_id);
    	slaveNodeServiceImpl.setCluster_id(cluster_id);
    	Thread thread = new Thread(slaveNodeServiceImpl); 
    	thread.start();
    	logger.info(" SlaveNodeController end datacfg_id {} trancfg_testid {} process_id {} ",datacfg_id,trancfg_testid,process_id);
    	return JsonResult.success();
    }
}
