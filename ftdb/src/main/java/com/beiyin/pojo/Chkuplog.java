package com.beiyin.pojo;

public class Chkuplog {

    private String chkuplog_type; //检查类型
    private String chkuplog_id; //对账编号
    private String chkuplog_success; //成功标识
    private String chkuplog_note; //对账说明

    public String getChkuplog_type() {
        return chkuplog_type;
    }

    public void setChkuplog_type(String chkuplog_type) {
        this.chkuplog_type = chkuplog_type;
    }

    public String getChkuplog_id() {
        return chkuplog_id;
    }

    public void setChkuplog_id(String chkuplog_id) {
        this.chkuplog_id = chkuplog_id;
    }

    public String getChkuplog_success() {
        return chkuplog_success;
    }

    public void setChkuplog_success(String chkuplog_success) {
        this.chkuplog_success = chkuplog_success;
    }

    public String getChkuplog_note() {
        return chkuplog_note;
    }

    public void setChkuplog_note(String chkuplog_note) {
        this.chkuplog_note = chkuplog_note;
    }

	public Chkuplog(String chkuplog_type, String chkuplog_id, String chkuplog_success, String chkuplog_note) {
		super();
		this.chkuplog_type = chkuplog_type;
		this.chkuplog_id = chkuplog_id;
		this.chkuplog_success = chkuplog_success;
		this.chkuplog_note = chkuplog_note;
	}
    
    
}
