package com.braggwealthmgmtcrm.dao;

import java.util.List;

import com.braggwealthmgmtcrm.dao.GenericDAO;
import com.braggwealthmgmtcrm.domain.MarketData;





public interface MarketDataDAO extends GenericDAO<MarketData, Integer> {
  
	List<MarketData> findAll();
	






}


