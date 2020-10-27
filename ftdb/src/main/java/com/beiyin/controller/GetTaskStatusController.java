package com.beiyin.controller;

import java.util.List;

import org.apache.ibatis.annotations.Param;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.alibaba.fastjson.JSON;
import com.beiyin.common.fastjson.JsonResult;
import com.beiyin.pojo.Clustercfg;
import com.beiyin.pojo.ProcessList;
import com.beiyin.pojo.ProcessListVo;
import com.beiyin.service.ProcessListService;

@RestController
public class GetTaskStatusController {
	
	@Autowired
    private ProcessListService processListService;
	
	@RequestMapping("/getProcessStatus")
	public JsonResult getInitStatus(@Param(value = "uuid")String uuid){
		ProcessList processList = processListService.getProcessStatus(uuid);
		return JsonResult.success(processList);
	}
	
	@RequestMapping("/getProcessList")
	public String getProcessList(){
		List<ProcessListVo> processList = processListService.getProcessList();
		return JSON.toJSONString(processList);
	}
	@RequestMapping("/getClusterList")
	public String getClusterList(){
		List<Clustercfg> clusterListList = processListService.getClusterList();
		return JSON.toJSONString(clusterListList);
	}
}
