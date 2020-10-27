package com.beiyin.pojo;


public class Trancfg {

    private String trancfg_testid; //评测编号
    private String trancfg_id; //交易代码
    private String trancfg_name; //交易名称
    private Integer trancfg_procnum; //实例数
    private Integer trancfg_runnum; //运行次数/实例
    private Integer trancfg_trannum; //事务粒度
    private String trancfg_brkpot; //断点启动
    private String trancfg_brktime; //断点停留时长

    public String getTrancfg_testid() {
        return trancfg_testid;
    }

    public void setTrancfg_testid(String trancfg_testid) {
        this.trancfg_testid = trancfg_testid;
    }

    public String getTrancfg_id() {
        return trancfg_id;
    }

    public void setTrancfg_id(String trancfg_id) {
        this.trancfg_id = trancfg_id;
    }

    public String getTrancfg_name() {
        return trancfg_name;
    }

    public void setTrancfg_name(String trancfg_name) {
        this.trancfg_name = trancfg_name;
    }

    public Integer getTrancfg_procnum() {
        return trancfg_procnum;
    }

    public void setTrancfg_procnum(Integer trancfg_procnum) {
        this.trancfg_procnum = trancfg_procnum;
    }

    public Integer getTrancfg_runnum() {
        return trancfg_runnum;
    }

    public void setTrancfg_runnum(Integer trancfg_runnum) {
        this.trancfg_runnum = trancfg_runnum;
    }

    public Integer getTrancfg_trannum() {
        return trancfg_trannum;
    }

    public void setTrancfg_trannum(Integer trancfg_trannum) {
        this.trancfg_trannum = trancfg_trannum;
    }

    public String getTrancfg_brkpot() {
        return trancfg_brkpot;
    }

    public void setTrancfg_brkpot(String trancfg_brkpot) {
        this.trancfg_brkpot = trancfg_brkpot;
    }

    public String getTrancfg_brktime() {
        return trancfg_brktime;
    }

    public void setTrancfg_brktime(String trancfg_brktime) {
        this.trancfg_brktime = trancfg_brktime;
    }
}
