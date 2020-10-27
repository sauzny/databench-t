package com.beiyin.mapper;

import java.math.BigDecimal;
import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.springframework.stereotype.Repository;

import com.beiyin.pojo.ChkuplogCount;
import com.beiyin.pojo.Tranlist;
import com.beiyin.pojo.TranlistCount;
import com.beiyin.pojo.Tranlog;
import com.beiyin.pojo.TranlogCount;

@Mapper
@Repository
public interface UniformityMapper {

	BigDecimal sumAccount();
	
	Integer tranlogBranchCount();
	
	List<TranlistCount> sumTranlistCount();
	
	Integer tranlogCount(Tranlog tranlog);

	Integer tranlistCount(Tranlist tranlist);

	List<TranlogCount> tranlogCostTimeCount(String tranlog_fld1);
	
	List<ChkuplogCount> chkuplogCount();
	
	List<String> accountInventory();

	Integer tranlogHistoryBranchCount();

	BigDecimal sumIncressAccount(String tranlist_fld2);
	
}
