package com.braggwealthmgmtcrm.dao;

import java.util.List;

import com.braggwealthmgmtcrm.dao.GenericDAO;
import com.braggwealthmgmtcrm.domain.Advisor;





public interface AdvisorDAO extends GenericDAO<Advisor, Integer> {
  
	List<Advisor> findAll();
	






}


