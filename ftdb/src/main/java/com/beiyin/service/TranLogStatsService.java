package com.beiyin.service;

import com.beiyin.pojo.TranLogStatsDTO;

import java.util.List;
import java.util.Map;

public interface TranLogStatsService {

    Map<String, List<Integer>> getTmcostList(String process_id);

    Map<String, List<TranLogStatsDTO>> getTmcostCount(String process_id);

}
