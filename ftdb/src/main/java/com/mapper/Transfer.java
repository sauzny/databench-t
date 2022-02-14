package com.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.springframework.stereotype.Repository;

import com.pojo.Account;
import com.pojo.Branch;
import com.pojo.Customer;
import com.pojo.Sjno;
import com.pojo.Tranlist;
import com.pojo.Tranlog;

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
