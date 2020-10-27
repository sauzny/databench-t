package com.beiyin.controller;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.beiyin.common.context.SpringContextUtils;
import com.beiyin.mapper.Salary;
import com.beiyin.pojo.SalaryBranchCount;
import com.beiyin.service.impl.SalaryServiceImpl;

@RestController
public class SalaryController {

    private final Logger logger = LoggerFactory.getLogger(SalaryController.class); 

	

    @Autowired
    private Salary salary;
    
    @RequestMapping("/salary")
    public String salary(){
        ExecutorService executor = Executors.newFixedThreadPool(1);
	    List<SalaryBranchCount> branchCountList = salary.countBranchSalary();
        SalaryServiceImpl salaryServiceImpl = SpringContextUtils.getBean(SalaryServiceImpl.class);
        salaryServiceImpl.setBranchCountList(branchCountList);
        executor.submit(salaryServiceImpl);
        executor.shutdown();
        try {
            executor.awaitTermination(Long.MAX_VALUE, TimeUnit.NANOSECONDS);
        } catch (InterruptedException e) {
            logger.error(" SalaryController salary thread InterruptedException {} ", e);
        }
        return "代发工资测试结束";
    }
}
