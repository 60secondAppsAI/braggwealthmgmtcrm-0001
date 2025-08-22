package com.braggwealthmgmtcrm.dao;

import java.util.List;

import com.braggwealthmgmtcrm.dao.GenericDAO;
import com.braggwealthmgmtcrm.domain.Investment;





public interface InvestmentDAO extends GenericDAO<Investment, Integer> {
  
	List<Investment> findAll();
	






}


