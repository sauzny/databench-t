package com.beiyin.pojo;

import java.sql.Timestamp;

public class TranlogTimeGapDTO {

    private Timestamp minTime;

    private Timestamp maxTime;

    public Timestamp getMinTime() {
        return minTime;
    }

    public void setMinTime(Timestamp minTime) {
        this.minTime = minTime;
    }

    public Timestamp getMaxTime() {
        return maxTime;
    }

    public void setMaxTime(Timestamp maxTime) {
        this.maxTime = maxTime;
    }

}
