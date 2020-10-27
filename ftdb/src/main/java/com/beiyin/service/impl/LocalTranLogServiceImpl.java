package com.beiyin.service.impl;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Service;

import com.beiyin.localMapper.LocalTranLogMapper;
import com.beiyin.pojo.Tranlog;
import com.beiyin.service.LocalTranLogService;

@Service
@Scope("prototype")
public class LocalTranLogServiceImpl extends Thread implements LocalTranLogService{
    @Autowired
    private LocalTranLogMapper localTranLogMapper;
    
    private Tranlog tranlog;
    
    private final Logger logger = LoggerFactory.getLogger(LocalTranLogServiceImpl.class); 
    @Override
	public void run() {
    	try {
    		localTranLogMapper.insertTranlog(tranlog);
    		logger.info("LocalTranLogServiceImpl run tranlog_date {} tranlog_branchid {} tranlog_branchseq {} success "
    				,tranlog.getTranlog_date(),tranlog.getTranlog_branchid(),tranlog.getTranlog_branchseq());
		} catch (Exception e) {
			logger.error("LocalTranLogServiceImpl run rollback tranlog_date {} tranlog_branchid {} tranlog_branchseq {} e {}" 
					,tranlog.getTranlog_date(),tranlog.getTranlog_branchid(),tranlog.getTranlog_branchseq(),e);
		}
	}
	public Tranlog getTranlog() {
		return tranlog;
	}
	public void setTranlog(Tranlog tranlog) {
		this.tranlog = tranlog;
	}

    
}