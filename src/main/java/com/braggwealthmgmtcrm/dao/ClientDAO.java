package com.braggwealthmgmtcrm.dao;

import java.util.List;

import com.braggwealthmgmtcrm.dao.GenericDAO;
import com.braggwealthmgmtcrm.domain.Client;





public interface ClientDAO extends GenericDAO<Client, Integer> {
  
	List<Client> findAll();
	






}


