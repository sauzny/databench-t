package com.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.springframework.stereotype.Repository;

import com.pojo.Runinfo;

@Mapper
@Repository
public interface RuninfoMapper {

    void insertRuninfo(Runinfo runinfo);

	Runinfo getRuninfoConfig(String process_id);

}
