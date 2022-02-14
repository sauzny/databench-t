package com.service;

import java.util.List;
import java.util.Map;

import com.pojo.TranLogStatsDTO;

public interface TranLogStatsService {

    Map<String, List<Integer>> getTmcostList(String process_id);

    Map<String, List<TranLogStatsDTO>> getTmcostCount(String process_id);

}
