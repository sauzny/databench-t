package com.beiyin.mapper;

import com.beiyin.pojo.*;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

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
