package com.beiyin.pojo;

public class TranLogStatsDTO {

    private Integer tmcost = 0;

    private long countNum = 0l;

    public Integer getTmcost() {
        return tmcost;
    }

    public void setTmcost(Integer tmcost) {
        this.tmcost = tmcost;
    }

    public Long getCountNum() {
        return countNum;
    }

    public void setCountNum(Long countNum) {
        this.countNum = countNum;
    }

    public TranLogStatsDTO(Integer tmcost, Long countNum) {
        this.tmcost = tmcost;
        this.countNum = countNum;
    }
}
