package com.mapper;

import java.math.BigDecimal;
import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.springframework.stereotype.Repository;

import com.pojo.SalaryBranchCount;
import com.pojo.Salarylist;

@Mapper
@Repository
public interface Salary {

	List<SalaryBranchCount> countBranchSalary();

	BigDecimal sumSalarylist(String salarylist_branchid);

	List<Salarylist> getSalarylistByBranchId(String salarylist_branchid);


}
