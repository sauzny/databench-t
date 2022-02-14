package com.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import com.pojo.Account;
import com.pojo.Branch;
import com.pojo.Customer;
import com.pojo.Salarylist;
import com.pojo.Sjno;

@Mapper
@Repository
public interface InitialData {

    void insertBranch(@Param("brs") List<Branch> brs);

    void insertSjno(@Param("sjs") List<Sjno> sjs);

    void insertCustomer(@Param("cus") List<Customer> cus);

    void insertAccount(@Param("acs") List<Account> acs);

    void insertSalaryList(@Param("sas") List<Salarylist> sas);

    Integer updateSjnoBale();

    Integer updateCustomerBale(@Param("from")int from, @Param("to")int to);

    Integer countBranch();
}
