package com.beiyin.controller;

import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.beiyin.service.ShowConfigService;

@Controller
@CrossOrigin(origins = "*", maxAge = 3600)
public class ShowConfigController {
	
	@Autowired ShowConfigService showConfigService;
	
	@RequestMapping("/getData")
	@ResponseBody
    public String getDataCfg(HttpServletResponse response) {
        return showConfigService.getDataConfig();
    }
	
	@RequestMapping("/getTranData")
	@ResponseBody
    public String getTranCfg(HttpServletResponse response) {
		return showConfigService.getTranConfig();
    }

}
