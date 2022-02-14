package com.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.pojo.TranLogStatsDTO;
import com.service.TranLogStatsService;

@RestController
public class TranLogStatsController {

    @Autowired
    TranLogStatsService tranLogStatsServiceImpl;

    @RequestMapping(value = "/sequence-time")
    public @ResponseBody
    Map<String, List<Integer>> getSequenceAndTimeCost(@RequestParam(value = "process_id")String process_id) {
        return tranLogStatsServiceImpl.getTmcostList(process_id);
    }

    @RequestMapping(value = "/time-count")
    public @ResponseBody
    Map<String, List<TranLogStatsDTO>> getTimeCostCount(@RequestParam(value = "process_id")String process_id) {
        return tranLogStatsServiceImpl.getTmcostCount(process_id);
    }
}
