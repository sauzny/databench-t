package com.beiyin.localMapper;

import java.util.List;

import com.beiyin.pojo.ProcessList;

public interface ProcessListMapper {
	
	ProcessList getProcessStatus(String uuid);
	
	void insertProcessList(ProcessList processList);

	List<ProcessList> getProcessList();

}
