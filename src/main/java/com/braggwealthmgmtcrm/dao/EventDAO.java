package com.braggwealthmgmtcrm.dao;

import java.util.List;

import com.braggwealthmgmtcrm.dao.GenericDAO;
import com.braggwealthmgmtcrm.domain.Event;





public interface EventDAO extends GenericDAO<Event, Integer> {
  
	List<Event> findAll();
	






}


