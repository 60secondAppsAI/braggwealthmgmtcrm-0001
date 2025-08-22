package com.braggwealthmgmtcrm.dao;

import java.util.List;

import com.braggwealthmgmtcrm.dao.GenericDAO;
import com.braggwealthmgmtcrm.domain.Document;





public interface DocumentDAO extends GenericDAO<Document, Integer> {
  
	List<Document> findAll();
	






}


