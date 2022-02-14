package com.service;

import java.util.List;

import com.pojo.Clustercfg;
import com.pojo.ProcessList;
import com.pojo.ProcessListVo;

public interface ProcessListService {
	
	ProcessList getProcessStatus(String uuid);

	List<ProcessListVo> getProcessList();

	List<Clustercfg> getClusterList();

}
