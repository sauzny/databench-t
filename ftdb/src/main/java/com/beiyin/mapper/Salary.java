package com.beiyin.mapper;

import java.math.BigDecimal;
import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.springframework.stereotype.Repository;

import com.beiyin.pojo.SalaryBranchCount;
import com.beiyin.pojo.Salarylist;

@Mapper
@Repository
public interface Salary {

	List<SalaryBranchCount> countBranchSalary();

	BigDecimal sumSalarylist(String salarylist_branchid);

	List<Salarylist> getSalarylistByBranchId(String salarylist_branchid);


}
