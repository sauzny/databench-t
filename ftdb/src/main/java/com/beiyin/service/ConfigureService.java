package com.beiyin.service;

import com.beiyin.pojo.DataConfig;
import com.beiyin.pojo.Trancfg;

public interface ConfigureService {

	DataConfig readDataConfig(String datacnfg_id);

	Trancfg readTranConfig(String trancfg_testid,String accountType);
	
}
