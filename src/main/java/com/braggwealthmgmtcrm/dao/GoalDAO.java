package com.braggwealthmgmtcrm.dao;

import java.util.List;

import com.braggwealthmgmtcrm.dao.GenericDAO;
import com.braggwealthmgmtcrm.domain.Goal;





public interface GoalDAO extends GenericDAO<Goal, Integer> {
  
	List<Goal> findAll();
	






}


