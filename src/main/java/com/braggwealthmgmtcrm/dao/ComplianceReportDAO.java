package com.braggwealthmgmtcrm.dao;

import java.util.List;

import com.braggwealthmgmtcrm.dao.GenericDAO;
import com.braggwealthmgmtcrm.domain.ComplianceReport;





public interface ComplianceReportDAO extends GenericDAO<ComplianceReport, Integer> {
  
	List<ComplianceReport> findAll();
	






}


