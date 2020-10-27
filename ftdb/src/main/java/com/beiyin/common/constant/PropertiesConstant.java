package com.beiyin.common.constant;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

/**
 * 配置文件常量
 *
 */
@Component
public class PropertiesConstant {
	@Value("${main.mapper.repeat}")
    private int repeat;

	public int getRepeat() {
		return repeat;
	}

	public void setRepeat(int repeat) {
		this.repeat = repeat;
	}
	
	
}
