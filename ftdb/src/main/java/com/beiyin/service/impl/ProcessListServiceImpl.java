package com.beiyin.service.impl;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Service;

import com.beiyin.localMapper.ClustercfgMapper;
import com.beiyin.localMapper.ProcessListMapper;
import com.beiyin.mapper.RuninfoMapper;
import com.beiyin.pojo.Clustercfg;
import com.beiyin.pojo.ProcessList;
import com.beiyin.pojo.ProcessListVo;
import com.beiyin.pojo.Runinfo;
import com.beiyin.service.ProcessListService;

@Service
@Scope("prototype")
public class ProcessListServiceImpl implements ProcessListService {
	@Autowired
	private ClustercfgMapper clustercfgMapper;
	@Autowired
    private ProcessListMapper processListMapper;
    @Autowired
    private RuninfoMapper runinfoMapper;
	public ProcessList getProcessStatus(String uuid) {
		ProcessList status = processListMapper.getProcessStatus(uuid);
		return status;
	}

	@Override
	public List<ProcessListVo> getProcessList() {
		List<ProcessList> list = processListMapper.getProcessList();
		List<ProcessListVo> listVo = new ArrayList<ProcessListVo>();
		if(list!=null&&list.size()>0) {
			SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");   
			for (ProcessList processList : list) {
				Runinfo runinfo = runinfoMapper.getRuninfoConfig(processList.getProcess_id());
				ProcessListVo processListVo = new ProcessListVo();
				processListVo.setProcess_id(processList.getProcess_id());
				processListVo.setProcess_content(processList.getProcess_content());
				processListVo.setProcess_time(df.format(processList.getProcess_time()));
				if(runinfo!=null) {
					processListVo.setDatacfg_content(runinfo.getRuninfo_cfg());
				}else {
					processListVo.setDatacfg_content("");
				}
				listVo.add(processListVo);
			}
		}
		return listVo;
	}

	@Override
	public List<Clustercfg> getClusterList() {
		return clustercfgMapper.getClustercfg();
	}

}
