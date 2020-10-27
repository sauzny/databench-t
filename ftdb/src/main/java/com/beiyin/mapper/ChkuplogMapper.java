package com.beiyin.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.springframework.stereotype.Repository;

import com.beiyin.pojo.Chkuplog;

@Mapper
@Repository
public interface ChkuplogMapper {

    void insertChkuplog(Chkuplog chkuplog);
}
