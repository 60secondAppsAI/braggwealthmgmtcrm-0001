package com.braggwealthmgmtcrm.dao;

import java.util.List;

import com.braggwealthmgmtcrm.dao.GenericDAO;
import com.braggwealthmgmtcrm.domain.AccessLog;





public interface AccessLogDAO extends GenericDAO<AccessLog, Integer> {
  
	List<AccessLog> findAll();
	






}


