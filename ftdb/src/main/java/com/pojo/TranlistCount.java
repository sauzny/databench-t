/*
 * Copyright 2022-2027 中国信息通信研究院云计算与大数据研究所
 * 
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 * 
 *      http://www.apache.org/licenses/LICENSE-2.0
 * 
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */ 
package com.pojo;

public class TranlistCount {

    private String tranlist_dcdir; //借贷方向
    private Double tranlist_total; //总数
	public String getTranlist_dcdir() {
		return tranlist_dcdir;
	}
	public void setTranlist_dcdir(String tranlist_dcdir) {
		this.tranlist_dcdir = tranlist_dcdir;
	}
	public Double getTranlist_total() {
		return tranlist_total;
	}
	public void setTranlist_total(Double tranlist_total) {
		this.tranlist_total = tranlist_total;
	}

 
    
}
