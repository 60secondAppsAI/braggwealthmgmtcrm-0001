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
import com.braggwealthmgmtcrm.dao.AuditTrailDAO;
import com.braggwealthmgmtcrm.domain.AuditTrail;
import com.braggwealthmgmtcrm.dto.AuditTrailDTO;
import com.braggwealthmgmtcrm.dto.AuditTrailSearchDTO;
import com.braggwealthmgmtcrm.dto.AuditTrailPageDTO;
import com.braggwealthmgmtcrm.dto.AuditTrailConvertCriteriaDTO;
import com.braggwealthmgmtcrm.dto.common.RequestDTO;
import com.braggwealthmgmtcrm.dto.common.ResultDTO;
import com.braggwealthmgmtcrm.service.AuditTrailService;
import com.braggwealthmgmtcrm.util.ControllerUtils;





@Service
public class AuditTrailServiceImpl extends GenericServiceImpl<AuditTrail, Integer> implements AuditTrailService {

    private final static Logger logger = LoggerFactory.getLogger(AuditTrailServiceImpl.class);

	@Autowired
	AuditTrailDAO auditTrailDao;

	


	@Override
	public GenericDAO<AuditTrail, Integer> getDAO() {
		return (GenericDAO<AuditTrail, Integer>) auditTrailDao;
	}
	
	public List<AuditTrail> findAll () {
		List<AuditTrail> auditTrails = auditTrailDao.findAll();
		
		return auditTrails;	
		
	}

	public ResultDTO addAuditTrail(AuditTrailDTO auditTrailDTO, RequestDTO requestDTO) {

		AuditTrail auditTrail = new AuditTrail();

		auditTrail.setAuditTrailId(auditTrailDTO.getAuditTrailId());


		auditTrail.setUserId(auditTrailDTO.getUserId());


		auditTrail.setAction(auditTrailDTO.getAction());


		auditTrail.setActionDate(auditTrailDTO.getActionDate());


		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());

		auditTrail = auditTrailDao.save(auditTrail);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<AuditTrail> getAllAuditTrails(Pageable pageable) {
		return auditTrailDao.findAll(pageable);
	}

	public Page<AuditTrail> getAllAuditTrails(Specification<AuditTrail> spec, Pageable pageable) {
		return auditTrailDao.findAll(spec, pageable);
	}

	public ResponseEntity<AuditTrailPageDTO> getAuditTrails(AuditTrailSearchDTO auditTrailSearchDTO) {
	
			Integer auditTrailId = auditTrailSearchDTO.getAuditTrailId(); 
 			Integer userId = auditTrailSearchDTO.getUserId(); 
 			String action = auditTrailSearchDTO.getAction(); 
   			String sortBy = auditTrailSearchDTO.getSortBy();
			String sortOrder = auditTrailSearchDTO.getSortOrder();
			String searchQuery = auditTrailSearchDTO.getSearchQuery();
			Integer page = auditTrailSearchDTO.getPage();
			Integer size = auditTrailSearchDTO.getSize();

	        Specification<AuditTrail> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, auditTrailId, "auditTrailId"); 
			
			spec = ControllerUtils.andIfNecessary(spec, userId, "userId"); 
			
			spec = ControllerUtils.andIfNecessary(spec, action, "action"); 
			
 			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

             cb.like(cb.lower(root.get("action")), "%" + searchQuery.toLowerCase() + "%") 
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

		Page<AuditTrail> auditTrails = this.getAllAuditTrails(spec, pageable);
		
		//System.out.println(String.valueOf(auditTrails.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(auditTrails.getTotalPages()));
		
		List<AuditTrail> auditTrailsList = auditTrails.getContent();
		
		AuditTrailConvertCriteriaDTO convertCriteria = new AuditTrailConvertCriteriaDTO();
		List<AuditTrailDTO> auditTrailDTOs = this.convertAuditTrailsToAuditTrailDTOs(auditTrailsList,convertCriteria);
		
		AuditTrailPageDTO auditTrailPageDTO = new AuditTrailPageDTO();
		auditTrailPageDTO.setAuditTrails(auditTrailDTOs);
		auditTrailPageDTO.setTotalElements(auditTrails.getTotalElements());
		return ResponseEntity.ok(auditTrailPageDTO);
	}

	public List<AuditTrailDTO> convertAuditTrailsToAuditTrailDTOs(List<AuditTrail> auditTrails, AuditTrailConvertCriteriaDTO convertCriteria) {
		
		List<AuditTrailDTO> auditTrailDTOs = new ArrayList<AuditTrailDTO>();
		
		for (AuditTrail auditTrail : auditTrails) {
			auditTrailDTOs.add(convertAuditTrailToAuditTrailDTO(auditTrail,convertCriteria));
		}
		
		return auditTrailDTOs;

	}
	
	public AuditTrailDTO convertAuditTrailToAuditTrailDTO(AuditTrail auditTrail, AuditTrailConvertCriteriaDTO convertCriteria) {
		
		AuditTrailDTO auditTrailDTO = new AuditTrailDTO();
		
		auditTrailDTO.setAuditTrailId(auditTrail.getAuditTrailId());

	
		auditTrailDTO.setUserId(auditTrail.getUserId());

	
		auditTrailDTO.setAction(auditTrail.getAction());

	
		auditTrailDTO.setActionDate(auditTrail.getActionDate());

	

		
		return auditTrailDTO;
	}

	public ResultDTO updateAuditTrail(AuditTrailDTO auditTrailDTO, RequestDTO requestDTO) {
		
		AuditTrail auditTrail = auditTrailDao.getById(auditTrailDTO.getAuditTrailId());

		auditTrail.setAuditTrailId(ControllerUtils.setValue(auditTrail.getAuditTrailId(), auditTrailDTO.getAuditTrailId()));

		auditTrail.setUserId(ControllerUtils.setValue(auditTrail.getUserId(), auditTrailDTO.getUserId()));

		auditTrail.setAction(ControllerUtils.setValue(auditTrail.getAction(), auditTrailDTO.getAction()));

		auditTrail.setActionDate(ControllerUtils.setValue(auditTrail.getActionDate(), auditTrailDTO.getActionDate()));



        auditTrail = auditTrailDao.save(auditTrail);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public AuditTrailDTO getAuditTrailDTOById(Integer auditTrailId) {
	
		AuditTrail auditTrail = auditTrailDao.getById(auditTrailId);
			
		
		AuditTrailConvertCriteriaDTO convertCriteria = new AuditTrailConvertCriteriaDTO();
		return(this.convertAuditTrailToAuditTrailDTO(auditTrail,convertCriteria));
	}







}
