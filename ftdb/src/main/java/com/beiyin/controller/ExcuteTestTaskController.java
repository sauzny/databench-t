package com.beiyin.controller;

import javax.servlet.http.HttpServletResponse;

import org.apache.ibatis.annotations.Param;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.beiyin.common.util.CommUtil;
import com.beiyin.common.util.DependenceUtil;
import com.beiyin.service.DispatchService;

@RestController
@CrossOrigin(origins = "*", maxAge = 3600)
public class ExcuteTestTaskController {
	private final Logger logger = LoggerFactory.getLogger(ExcuteTestTaskController.class);
	
	@Autowired
	private DispatchService dispatchService;
	
	@RequestMapping("/testTask")
	@ResponseBody
	public String dealTestTask(@Param(value = "datacfg_id")String datacfg_id,
		@Param(value = "trancfg_testid")String trancfg_testid,@Param(value = "isolationLevel")String isolationLevel,
		HttpServletResponse response){
		//response.setHeader("Access-Control-Allow-Origin", "*");
		new Thread((new Runnable() {
			public void run() {
				try {
					Thread.sleep(500);
					dispatchService.testTask(datacfg_id, trancfg_testid, isolationLevel);
				} catch (InterruptedException e) {
					logger.info("ExcuteTestTaskController dealTestTask occur error:{}", e.getMessage());
				}
			}
		})).start();
		return DependenceUtil.responseResult(0, "正在执行业务操作，请稍后......", CommUtil.getRandomUUID());
	}
	

}
