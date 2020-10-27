package com.beiyin.pojo;

public class TranlogCount {

    private String trancfg_type; //业务类型
    private Double total_cost; //总耗时
    private Double avg_cost; //平均耗时
    private Double max_cost; //最大耗时
    private Integer num; //总数
	public String getTrancfg_type() {
		return trancfg_type;
	}
	public void setTrancfg_type(String trancfg_type) {
		this.trancfg_type = trancfg_type;
	}
	public Double getTotal_cost() {
		return total_cost;
	}
	public void setTotal_cost(Double total_cost) {
		this.total_cost = total_cost;
	}
	public Double getAvg_cost() {
		return avg_cost;
	}
	public void setAvg_cost(Double avg_cost) {
		this.avg_cost = avg_cost;
	}
	public Double getMax_cost() {
		return max_cost;
	}
	public void setMax_cost(Double max_cost) {
		this.max_cost = max_cost;
	}
	public Integer getNum() {
		return num;
	}
	public void setNum(Integer num) {
		this.num = num;
	}

    
}
