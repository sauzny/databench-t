package com.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.springframework.stereotype.Repository;

import com.pojo.Chkuplog;

@Mapper
@Repository
public interface ChkuplogMapper {

    void insertChkuplog(Chkuplog chkuplog);
}
