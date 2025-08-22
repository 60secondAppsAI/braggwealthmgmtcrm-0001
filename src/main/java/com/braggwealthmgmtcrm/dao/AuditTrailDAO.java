package com.braggwealthmgmtcrm.dao;

import java.util.List;

import com.braggwealthmgmtcrm.dao.GenericDAO;
import com.braggwealthmgmtcrm.domain.AuditTrail;





public interface AuditTrailDAO extends GenericDAO<AuditTrail, Integer> {
  
	List<AuditTrail> findAll();
	






}


