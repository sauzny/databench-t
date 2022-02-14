package com.service;

import com.pojo.DataConfig;
import com.pojo.Trancfg;

public interface ConfigureService {

	DataConfig readDataConfig(String datacnfg_id);

	Trancfg readTranConfig(String trancfg_testid,String accountType);
	
}
