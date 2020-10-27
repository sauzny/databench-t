package com.beiyin.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.springframework.stereotype.Repository;

@Mapper
@Repository
public interface DataCleanMapper {
	void cleanChkuplog();
	void cleanTranlist();
	void executeRecoverySql(String sqlParam);
	void updateBranch();
	void updateSjno();
	void updateCustomer();
	void updateAccount();
	void updateAccountERROR();
	void updateSjnoBale();
	void updateCustomerBale();
}
