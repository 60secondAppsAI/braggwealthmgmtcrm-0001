package com.braggwealthmgmtcrm.dao;

import java.util.List;

import com.braggwealthmgmtcrm.dao.GenericDAO;
import com.braggwealthmgmtcrm.domain.Task;





public interface TaskDAO extends GenericDAO<Task, Integer> {
  
	List<Task> findAll();
	






}


