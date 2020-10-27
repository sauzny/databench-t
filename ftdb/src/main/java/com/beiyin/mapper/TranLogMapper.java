package com.beiyin.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;
@Mapper
@Repository
public interface TranLogMapper {
	
	void insertTranlogHistory(@Param("num_count")int num_count,@Param("tranlog_strtime")long tranlog_strtime);
	
	void deleteTranlog(@Param("num_count")int num_count,@Param("tranlog_strtime")long tranlog_strtime);

}
