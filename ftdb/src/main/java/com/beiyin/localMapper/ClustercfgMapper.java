package com.beiyin.localMapper;

import java.util.List;

import com.beiyin.pojo.Clustercfg;

public interface ClustercfgMapper {

	List<Clustercfg> getClustercfg();
	
	void updateClustercfg(Clustercfg clustercfg);

	int addClustercfg(Clustercfg clustercfg);

	int deleteClustercfg(String cluster_id);

	Clustercfg getClustercfgById(String cluster_id);
}
