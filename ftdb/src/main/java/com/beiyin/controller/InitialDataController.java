package com.beiyin.controller;

import java.util.List;
import java.util.Map;
import java.util.UUID;

import org.apache.ibatis.annotations.Param;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.beiyin.common.constant.ClusterConstant;
import com.beiyin.common.context.SpringContextUtils;
import com.beiyin.common.fastjson.JsonResult;
import com.beiyin.localMapper.ClustercfgMapper;
import com.beiyin.pojo.Clustercfg;
import com.beiyin.service.impl.DataRecoveryServiceImpl;
import com.beiyin.service.impl.InitialDataServiceImpl;

@RestController
public class InitialDataController {

    private final Logger logger = LoggerFactory.getLogger(InitialDataController.class); 

    @Autowired
	private RestTemplate restTemplate;
    @Autowired
    private ClustercfgMapper clustercfgMapper;
    
    @RequestMapping("/begin")
    public JsonResult begin(@Param(value = "datacfg_id")String datacfg_id) {
    	try {
    		List<Clustercfg> clusterList = clustercfgMapper.getClustercfg();
            for(Clustercfg clustercfg:clusterList) {
            	if(ClusterConstant.CLUSTER_MASTER.equals(clustercfg.getCluster_type())) {
                	String process_id = UUID.randomUUID().toString().replace("-", "");
            		JSONObject json = new JSONObject();
            		json.put("datacfg_id", datacfg_id);
            		json.put("process_id", process_id);
            		HttpHeaders headers = new HttpHeaders();
                    headers.setContentType(MediaType.APPLICATION_JSON_UTF8);
                    HttpEntity<JSONObject> entity = new HttpEntity<JSONObject>(JSON.parseObject(json.toJSONString()), headers);
                	logger.info(" InitialDataController begin init {} ",json.toJSONString());
                    HttpEntity<String> resultObj = restTemplate.exchange(clustercfg.getCluster_url()+"init", HttpMethod.POST, entity, String.class);
            		JsonResult jsonResult = JSON.parseObject(resultObj.getBody(), JsonResult.class);
                	logger.info(" InitialDataController begin init result {} ",jsonResult.toString());
                	jsonResult.setData(process_id);
            		return jsonResult;
            	}
            }
		} catch (Exception e) {
        	logger.error(" InitialDataController begin is error {} ",e);
		}
		return JsonResult.failure(" cluster master is not exist ");
    }
    
    @RequestMapping(value = {"/init"}, method = RequestMethod.POST)
    public JsonResult init(@RequestBody Map<String, String> param){
    	String datacfg_id = param.get("datacfg_id");
    	String process_id = param.get("process_id");
    	logger.info(" InitialDataController begin datacfg_id {} process_id {} ",datacfg_id,process_id);
    	InitialDataServiceImpl initialDataServiceImpl = SpringContextUtils.getBean(InitialDataServiceImpl.class);
    	initialDataServiceImpl.setDatacfg_id(datacfg_id);
    	initialDataServiceImpl.setProcess_id(process_id);
    	Thread thread = new Thread(initialDataServiceImpl); 
    	thread.start();
    	logger.info(" InitialDataController end datacfg_id {} process_id {} ",datacfg_id,process_id);
    	return JsonResult.success();
    }
    
    @RequestMapping("/datarecovery")
    public JsonResult datarecovery() {
    	DataRecoveryServiceImpl dataRecoveryServiceImpl = SpringContextUtils.getBean(DataRecoveryServiceImpl.class);
    	Thread thread = new Thread(dataRecoveryServiceImpl); 
    	thread.start();
    	return JsonResult.success();
    }
}
