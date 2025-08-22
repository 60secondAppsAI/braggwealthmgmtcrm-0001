package com.braggwealthmgmtcrm.service.impl;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;
import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;



import com.braggwealthmgmtcrm.dao.GenericDAO;
import com.braggwealthmgmtcrm.service.GenericService;
import com.braggwealthmgmtcrm.service.impl.GenericServiceImpl;
import com.braggwealthmgmtcrm.dao.ComplianceReportDAO;
import com.braggwealthmgmtcrm.domain.ComplianceReport;
import com.braggwealthmgmtcrm.dto.ComplianceReportDTO;
import com.braggwealthmgmtcrm.dto.ComplianceReportSearchDTO;
import com.braggwealthmgmtcrm.dto.ComplianceReportPageDTO;
import com.braggwealthmgmtcrm.dto.ComplianceReportConvertCriteriaDTO;
import com.braggwealthmgmtcrm.dto.common.RequestDTO;
import com.braggwealthmgmtcrm.dto.common.ResultDTO;
import com.braggwealthmgmtcrm.service.ComplianceReportService;
import com.braggwealthmgmtcrm.util.ControllerUtils;





@Service
public class ComplianceReportServiceImpl extends GenericServiceImpl<ComplianceReport, Integer> implements ComplianceReportService {

    private final static Logger logger = LoggerFactory.getLogger(ComplianceReportServiceImpl.class);

	@Autowired
	ComplianceReportDAO complianceReportDao;

	


	@Override
	public GenericDAO<ComplianceReport, Integer> getDAO() {
		return (GenericDAO<ComplianceReport, Integer>) complianceReportDao;
	}
	
	public List<ComplianceReport> findAll () {
		List<ComplianceReport> complianceReports = complianceReportDao.findAll();
		
		return complianceReports;	
		
	}

	public ResultDTO addComplianceReport(ComplianceReportDTO complianceReportDTO, RequestDTO requestDTO) {

		ComplianceReport complianceReport = new ComplianceReport();

		complianceReport.setComplianceReportId(complianceReportDTO.getComplianceReportId());


		complianceReport.setClientId(complianceReportDTO.getClientId());


		complianceReport.setDate(complianceReportDTO.getDate());


		complianceReport.setStatus(complianceReportDTO.getStatus());


		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());

		complianceReport = complianceReportDao.save(complianceReport);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<ComplianceReport> getAllComplianceReports(Pageable pageable) {
		return complianceReportDao.findAll(pageable);
	}

	public Page<ComplianceReport> getAllComplianceReports(Specification<ComplianceReport> spec, Pageable pageable) {
		return complianceReportDao.findAll(spec, pageable);
	}

	public ResponseEntity<ComplianceReportPageDTO> getComplianceReports(ComplianceReportSearchDTO complianceReportSearchDTO) {
	
			Integer complianceReportId = complianceReportSearchDTO.getComplianceReportId(); 
 			Integer clientId = complianceReportSearchDTO.getClientId(); 
   			String status = complianceReportSearchDTO.getStatus(); 
 			String sortBy = complianceReportSearchDTO.getSortBy();
			String sortOrder = complianceReportSearchDTO.getSortOrder();
			String searchQuery = complianceReportSearchDTO.getSearchQuery();
			Integer page = complianceReportSearchDTO.getPage();
			Integer size = complianceReportSearchDTO.getSize();

	        Specification<ComplianceReport> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, complianceReportId, "complianceReportId"); 
			
			spec = ControllerUtils.andIfNecessary(spec, clientId, "clientId"); 
			
 			
			spec = ControllerUtils.andIfNecessary(spec, status, "status"); 
			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

             cb.like(cb.lower(root.get("status")), "%" + searchQuery.toLowerCase() + "%") 
		));}
		
		Sort sort = Sort.unsorted();
		if (sortBy != null && !sortBy.isEmpty() && sortOrder != null && !sortOrder.isEmpty()) {
			if (sortOrder.equalsIgnoreCase("asc")) {
				sort = Sort.by(sortBy).ascending();
			} else if (sortOrder.equalsIgnoreCase("desc")) {
				sort = Sort.by(sortBy).descending();
			}
		}
		Pageable pageable = PageRequest.of(page, size, sort);

		Page<ComplianceReport> complianceReports = this.getAllComplianceReports(spec, pageable);
		
		//System.out.println(String.valueOf(complianceReports.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(complianceReports.getTotalPages()));
		
		List<ComplianceReport> complianceReportsList = complianceReports.getContent();
		
		ComplianceReportConvertCriteriaDTO convertCriteria = new ComplianceReportConvertCriteriaDTO();
		List<ComplianceReportDTO> complianceReportDTOs = this.convertComplianceReportsToComplianceReportDTOs(complianceReportsList,convertCriteria);
		
		ComplianceReportPageDTO complianceReportPageDTO = new ComplianceReportPageDTO();
		complianceReportPageDTO.setComplianceReports(complianceReportDTOs);
		complianceReportPageDTO.setTotalElements(complianceReports.getTotalElements());
		return ResponseEntity.ok(complianceReportPageDTO);
	}

	public List<ComplianceReportDTO> convertComplianceReportsToComplianceReportDTOs(List<ComplianceReport> complianceReports, ComplianceReportConvertCriteriaDTO convertCriteria) {
		
		List<ComplianceReportDTO> complianceReportDTOs = new ArrayList<ComplianceReportDTO>();
		
		for (ComplianceReport complianceReport : complianceReports) {
			complianceReportDTOs.add(convertComplianceReportToComplianceReportDTO(complianceReport,convertCriteria));
		}
		
		return complianceReportDTOs;

	}
	
	public ComplianceReportDTO convertComplianceReportToComplianceReportDTO(ComplianceReport complianceReport, ComplianceReportConvertCriteriaDTO convertCriteria) {
		
		ComplianceReportDTO complianceReportDTO = new ComplianceReportDTO();
		
		complianceReportDTO.setComplianceReportId(complianceReport.getComplianceReportId());

	
		complianceReportDTO.setClientId(complianceReport.getClientId());

	
		complianceReportDTO.setDate(complianceReport.getDate());

	
		complianceReportDTO.setStatus(complianceReport.getStatus());

	

		
		return complianceReportDTO;
	}

	public ResultDTO updateComplianceReport(ComplianceReportDTO complianceReportDTO, RequestDTO requestDTO) {
		
		ComplianceReport complianceReport = complianceReportDao.getById(complianceReportDTO.getComplianceReportId());

		complianceReport.setComplianceReportId(ControllerUtils.setValue(complianceReport.getComplianceReportId(), complianceReportDTO.getComplianceReportId()));

		complianceReport.setClientId(ControllerUtils.setValue(complianceReport.getClientId(), complianceReportDTO.getClientId()));

		complianceReport.setDate(ControllerUtils.setValue(complianceReport.getDate(), complianceReportDTO.getDate()));

		complianceReport.setStatus(ControllerUtils.setValue(complianceReport.getStatus(), complianceReportDTO.getStatus()));



        complianceReport = complianceReportDao.save(complianceReport);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public ComplianceReportDTO getComplianceReportDTOById(Integer complianceReportId) {
	
		ComplianceReport complianceReport = complianceReportDao.getById(complianceReportId);
			
		
		ComplianceReportConvertCriteriaDTO convertCriteria = new ComplianceReportConvertCriteriaDTO();
		return(this.convertComplianceReportToComplianceReportDTO(complianceReport,convertCriteria));
	}







}
