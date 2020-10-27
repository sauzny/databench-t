package com.beiyin.mapper;

import com.beiyin.pojo.Account;
import com.beiyin.pojo.Branch;
import com.beiyin.pojo.Customer;
import com.beiyin.pojo.Sjno;
import com.beiyin.pojo.Tranlist;
import com.beiyin.pojo.Tranlog;

import org.apache.ibatis.annotations.Mapper;
import org.springframework.stereotype.Repository;

@Mapper
@Repository
public interface Transfer {

    void transferFrom(Account ac);

    void transferTo(Account ac);
    
    Account readAccount(String account_id);
    
    Account readTransactionalAccount(String account_id);
    
    void transferFromSjno(Sjno sj);

    void transferToSjno(Sjno sj);
    
    Branch readTransactionalBranchSeq(String branch_id);

    void insertTranlist(Tranlist tranlist);
    
    void updateBranch(String branch_id);

    void insertTranlog(Tranlog tranlog);

    void updateCustomerFrom(Customer ct);

    void updateCustomerTo(Customer ct);
}
