package com.braggwealthmgmtcrm.dao;

import java.util.List;

import com.braggwealthmgmtcrm.dao.GenericDAO;
import com.braggwealthmgmtcrm.domain.Meeting;





public interface MeetingDAO extends GenericDAO<Meeting, Integer> {
  
	List<Meeting> findAll();
	






}


