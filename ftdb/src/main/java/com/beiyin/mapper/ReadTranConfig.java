package com.beiyin.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.springframework.stereotype.Repository;

import com.beiyin.pojo.Trancfg;

@Mapper
@Repository
public interface ReadTranConfig {
	List<Trancfg> readTranConfig(Trancfg trancfg);

}
