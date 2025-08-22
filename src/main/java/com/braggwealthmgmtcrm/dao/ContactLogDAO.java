package com.braggwealthmgmtcrm.dao;

import java.util.List;

import com.braggwealthmgmtcrm.dao.GenericDAO;
import com.braggwealthmgmtcrm.domain.ContactLog;





public interface ContactLogDAO extends GenericDAO<ContactLog, Integer> {
  
	List<ContactLog> findAll();
	






}


