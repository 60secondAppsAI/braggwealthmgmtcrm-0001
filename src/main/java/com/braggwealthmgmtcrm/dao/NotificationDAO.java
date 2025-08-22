package com.braggwealthmgmtcrm.dao;

import java.util.List;

import com.braggwealthmgmtcrm.dao.GenericDAO;
import com.braggwealthmgmtcrm.domain.Notification;





public interface NotificationDAO extends GenericDAO<Notification, Integer> {
  
	List<Notification> findAll();
	






}


