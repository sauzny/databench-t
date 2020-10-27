package com.beiyin.pojo;

public class TranlogWithOrderDTO {

    public Long getUnixStrTime() {
        return unixStrTime;
    }

    public void setUnixStrTime(Long unixStrTime) {
        this.unixStrTime = unixStrTime;
    }

    public Integer getTmcost() {
        return tmcost;
    }

    public void setTmcost(Integer tmcost) {
        this.tmcost = tmcost;
    }

    private Long unixStrTime;

    private Integer tmcost;

}
