package com.beiyin.localMapper;

import com.beiyin.pojo.TranLogStatsDTO;
import com.beiyin.pojo.TranlogTimeGapDTO;
import com.beiyin.pojo.TranlogWithOrderDTO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import com.beiyin.pojo.Tranlog;
import com.beiyin.pojo.TranlogCount;

import java.util.List;

@Mapper
@Repository
public interface LocalTranLogMapper {
    void insertTranlog(Tranlog tranlog);
	void insertTranlogHistory(@Param("num_count")int num_count,@Param("tranlog_strtime")long tranlog_strtime);

	void deleteTranlog(@Param("num_count")int num_count,@Param("tranlog_strtime")long tranlog_strtime);
	Long countTranlog(Tranlog tranlog);
    List<Integer> findTmcostByTrancfgid(@Param("tranlog_trancfgid") String tranlog_trancfgid, @Param("process_id") String process_id);
    List<TranLogStatsDTO> findTmcostCountByTrancfgid(@Param("tranlog_trancfgid") String tranlog_trancfgid, @Param("process_id") String process_id);
    TranlogTimeGapDTO findMinAndMaxTimeByTrancfgid(@Param("tranlog_trancfgid")String tranlog_trancfgid);
    Integer findTmcostWithSpaceByTrancfgid(@Param("tranlog_trancfgid") String tranlog_trancfgid, @Param("unixStartTime") Long unixStartTime);
    List<TranlogWithOrderDTO> findTmcostWithFilterByTrancfgid(@Param("tranlog_trancfgid") String tranlog_trancfgid, @Param("index") Integer index, @Param("unixStartTime") Long unixStartTime, @Param("process_id") String process_id);
	List<TranlogCount> tranlogCostTimeCount(String tranlog_fld1);
}
