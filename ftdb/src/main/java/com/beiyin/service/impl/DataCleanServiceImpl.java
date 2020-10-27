package com.beiyin.service.impl;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Service;

import com.beiyin.mapper.DataCleanMapper;
import com.beiyin.service.DataCleanService;

@Service
@Scope("prototype")
public class DataCleanServiceImpl implements DataCleanService,Runnable{

    private final Logger logger = LoggerFactory.getLogger(DataCleanServiceImpl.class); 

    @Autowired
    DataCleanMapper dataCleanMapper;
	public void run() {
		try {
			logger.info(" DataCleanMapper begin cleanChkuplog ");
			dataCleanMapper.cleanChkuplog();
			logger.info(" DataCleanMapper end cleanChkuplog ");
			logger.info(" DataCleanMapper begin cleanTranlist ");
			dataCleanMapper.cleanTranlist();
			logger.info(" DataCleanMapper end cleanTranlist ");
		} catch (Exception e) {
			logger.error(" DataCleanServiceImpl run error {} ",e);
		}
	}

    
}