package com.beiyin.service.impl;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.jdbc.datasource.DataSourceTransactionManager;
import org.springframework.stereotype.Service;
import org.springframework.transaction.TransactionDefinition;
import org.springframework.transaction.TransactionStatus;

import com.beiyin.common.constant.AccountConstant;
import com.beiyin.common.constant.ChkuplogConstant;
import com.beiyin.localMapper.LocalTranLogMapper;
import com.beiyin.mapper.ChkuplogMapper;
import com.beiyin.mapper.UniformityMapper;
import com.beiyin.pojo.Chkuplog;
import com.beiyin.pojo.Tranlog;
import com.beiyin.service.DurabilityService;

@Service
@Scope("prototype")
public class DurabilityServiceImpl extends Thread implements DurabilityService{
    @Autowired
    private ChkuplogMapper chkuplogMapper;
    @Autowired
    DataSourceTransactionManager dataSourceTransactionManager;
    @Autowired
    TransactionDefinition transactionDefinition;
    @Autowired
    private UniformityMapper uniformityMapper;    
    @Autowired
    private LocalTranLogMapper localTranLogMapper; 
    
    private final Logger logger = LoggerFactory.getLogger(DurabilityServiceImpl.class); 
    
    @Override
	public void run() {
    	logger.info("持久性检测线程启动了");
    	Tranlog tranlogSalary = new Tranlog();
    	Integer mainTranLogCount = uniformityMapper.tranlogCount(tranlogSalary);
    	if(mainTranLogCount==null) {
    		mainTranLogCount = 0;
    	}
    	Tranlog param = new Tranlog();
    	Long localTranLogCount = localTranLogMapper.countTranlog(param);
    	if(localTranLogCount==null) {
    		localTranLogCount = 0l;
    	}
    	if(mainTranLogCount.intValue()==localTranLogCount.intValue()) {
    		//如果业务库与本地库tranlog表数量一致，则持久性测试通过
    		logger.info(" DurabilityServiceImpl Durability success ");
        	insertChkuplog(new Chkuplog(ChkuplogConstant.CHKUPLOG_TYPE_D,System.currentTimeMillis()+"",AccountConstant.ACCOUNT_TRAN_SUCCESS,"DurabilityServiceImpl Durability success "));
    	}else {
    		logger.info(" DurabilityServiceImpl Durability failure mainTranLogCount {} localTranLogCount {} ",mainTranLogCount,localTranLogCount);
        	insertChkuplog(new Chkuplog(ChkuplogConstant.CHKUPLOG_TYPE_D,System.currentTimeMillis()+"",AccountConstant.ACCOUNT_TRAN_FAILURE,"DurabilityServiceImpl Durability failure "+mainTranLogCount+" "+localTranLogCount));
    	}
    	logger.info("持久性检测线程结束了");
	}
    
	/**
	 * 插入列表
	 * @param chkuplog
	 */
    public void insertChkuplog(Chkuplog chkuplog) {
    	TransactionStatus transactionStatus = null;
    	try {
    		transactionStatus = dataSourceTransactionManager.getTransaction(transactionDefinition);
    		chkuplogMapper.insertChkuplog(chkuplog);
    		logger.info(" DurabilityServiceImpl insertChkuplog  success ");
        	dataSourceTransactionManager.commit(transactionStatus);//提交
		} catch (Exception e) {
			logger.error(" DurabilityServiceImpl insertChkuplog  rollback e {}" ,e);
	    	dataSourceTransactionManager.rollback(transactionStatus);
		}
	}

}