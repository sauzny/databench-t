package com.beiyin.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.springframework.stereotype.Repository;

import com.beiyin.pojo.Runinfo;

@Mapper
@Repository
public interface RuninfoMapper {

    void insertRuninfo(Runinfo runinfo);

	Runinfo getRuninfoConfig(String process_id);

}
