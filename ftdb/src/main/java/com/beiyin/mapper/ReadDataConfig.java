package com.beiyin.mapper;

import com.beiyin.pojo.DataConfig;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.springframework.stereotype.Repository;

@Mapper
@Repository
public interface ReadDataConfig {

     DataConfig readDataCfg(String datacfg_id);
     
     List<DataConfig> readAllDataCfg();
}
