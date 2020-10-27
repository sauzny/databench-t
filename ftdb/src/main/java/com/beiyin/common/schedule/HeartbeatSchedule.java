package com.beiyin.common.schedule;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.beiyin.common.constant.ClusterConstant;
import com.beiyin.common.fastjson.JsonResult;
import com.beiyin.localMapper.ClustercfgMapper;
import com.beiyin.pojo.Clustercfg;

@Component
@Configuration // 1.主要用于标记配置类，兼备Component的效果。
public class HeartbeatSchedule {
	private final Logger logger = LoggerFactory.getLogger(HeartbeatSchedule.class);
	public static boolean isMaster = false;
	@Autowired
	private RestTemplate restTemplate;
	@Autowired
	private ClustercfgMapper clustercfgMapper;

	@Scheduled(cron = "*/5 * * * * ?")
	private void moveTranlog() {
		if(!isMaster) {
			return;
		}
		List<Clustercfg> clusterList = clustercfgMapper.getClustercfg();
		Map<String, Clustercfg> slaveMap = new HashMap<String, Clustercfg>();
		Clustercfg master = null;
		for (Clustercfg clustercfg : clusterList) {
			if (ClusterConstant.CLUSTER_SLAVE.equals(clustercfg.getCluster_type())) {
				slaveMap.put(clustercfg.getCluster_id(), clustercfg);
			} else if (ClusterConstant.CLUSTER_MASTER.equals(clustercfg.getCluster_type())) {
				master = clustercfg;
			}
		}
		if (master == null || slaveMap.size() < 1) {
			return;
		}
		master.setCluster_stat(ClusterConstant.SLAVE_SUCCESS);
		clustercfgMapper.updateClustercfg(master);
		for (String clustercfg : slaveMap.keySet()) {
			try {
				JSONObject json = new JSONObject();
        		HttpHeaders headers = new HttpHeaders();
                headers.setContentType(MediaType.APPLICATION_JSON_UTF8);
                HttpEntity<JSONObject> entity = new HttpEntity<JSONObject>(JSON.parseObject(json.toJSONString()), headers);
            	logger.info(" HeartbeatSchedule send slave {} ",json.toJSONString());
                HttpEntity<String> resultObj = restTemplate.exchange(slaveMap.get(clustercfg).getCluster_url()+"heartbeat", HttpMethod.POST, entity, String.class);
        		JsonResult jsonResult = JSON.parseObject(resultObj.getBody(), JsonResult.class);
            	logger.info(" HeartbeatSchedule result slave {} ",jsonResult.toString());
        		if(jsonResult.getCode()==0) {
        			slaveMap.get(clustercfg).setCluster_stat(ClusterConstant.SLAVE_SUCCESS);
        			clustercfgMapper.updateClustercfg(slaveMap.get(clustercfg));
        		}else {
        			slaveMap.get(clustercfg).setCluster_stat(ClusterConstant.SLAVE_FAILURE);
        			clustercfgMapper.updateClustercfg(slaveMap.get(clustercfg));
        		}
			} catch (Exception e) {
				logger.error(" HeartbeatSchedule send slave is error {} ", e.getMessage());
			}
		}
	}
}
