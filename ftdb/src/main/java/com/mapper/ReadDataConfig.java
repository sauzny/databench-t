package com.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.springframework.stereotype.Repository;

import com.pojo.DataConfig;

@Mapper
@Repository
public interface ReadDataConfig {

     DataConfig readDataCfg(String datacfg_id);
     
     List<DataConfig> readAllDataCfg();
}
