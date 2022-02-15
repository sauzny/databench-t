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
