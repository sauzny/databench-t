package com.beiyin.service;

import java.util.List;

import com.beiyin.pojo.Clustercfg;
import com.beiyin.pojo.ProcessList;
import com.beiyin.pojo.ProcessListVo;

public interface ProcessListService {
	
	ProcessList getProcessStatus(String uuid);

	List<ProcessListVo> getProcessList();

	List<Clustercfg> getClusterList();

}
