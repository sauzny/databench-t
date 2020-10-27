package com.beiyin.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.springframework.stereotype.Repository;

import com.beiyin.pojo.Tranlist;

@Mapper
@Repository
public interface QueryAccount {

	List<Tranlist> queryTranlist(Tranlist param);


}
