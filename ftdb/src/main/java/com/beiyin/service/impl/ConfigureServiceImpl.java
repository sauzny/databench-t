package com.beiyin.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.beiyin.mapper.ReadDataConfig;
import com.beiyin.mapper.ReadTranConfig;
import com.beiyin.pojo.DataConfig;
import com.beiyin.pojo.Trancfg;
import com.beiyin.service.ConfigureService;

@Service
public class ConfigureServiceImpl implements ConfigureService {

    @Autowired
    private ReadTranConfig readTranConfig;

    @Autowired
    private ReadDataConfig readDataCfg;
    
    @Override
    public DataConfig readDataConfig(String datacnfg_id) {
        DataConfig df = readDataCfg.readDataCfg(datacnfg_id);
      	return df;
    }

    @Override
    public Trancfg readTranConfig(String trancfg_testid,String accountType) {
        Trancfg param = new Trancfg();
        param.setTrancfg_testid(trancfg_testid);
        param.setTrancfg_id(accountType);
      	List<Trancfg> tfList = readTranConfig.readTranConfig(param);
      	if(tfList.size()>0) {
      		return tfList.get(0);
      	}else {
      		return null;
      	}
    }
}