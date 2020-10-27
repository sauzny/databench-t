package com.beiyin.service.impl;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Service;

import com.beiyin.mapper.DataCleanMapper;
import com.beiyin.service.DataRecoveryService;

@Service
@Scope("prototype")
public class DataRecoveryServiceImpl implements DataRecoveryService,Runnable{

    private final Logger logger = LoggerFactory.getLogger(DataRecoveryServiceImpl.class); 

    @Autowired
    DataCleanMapper dataCleanMapper;
	public void run() {
		try {
			logger.info(" DataRecoveryServiceImpl begin run ");
			dataCleanMapper.updateBranch();
			dataCleanMapper.updateSjno();
			dataCleanMapper.updateCustomer();
			dataCleanMapper.updateAccount();
			dataCleanMapper.updateAccountERROR();
			dataCleanMapper.updateSjnoBale();
			dataCleanMapper.updateCustomerBale();
						logger.info(" DataRecoveryServiceImpl end run ");
		} catch (Exception e) {
			e.printStackTrace();
			logger.error(" DataRecoveryServiceImpl run error {} ",e);
		}
	}

    
}