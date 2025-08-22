package com.braggwealthmgmtcrm.dao;

import java.util.List;

import com.braggwealthmgmtcrm.dao.GenericDAO;
import com.braggwealthmgmtcrm.domain.Fee;





public interface FeeDAO extends GenericDAO<Fee, Integer> {
  
	List<Fee> findAll();
	






}


