package com.braggwealthmgmtcrm.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.braggwealthmgmtcrm.domain.AuditTrail;
import com.braggwealthmgmtcrm.dto.AuditTrailDTO;
import com.braggwealthmgmtcrm.dto.AuditTrailSearchDTO;
import com.braggwealthmgmtcrm.dto.AuditTrailPageDTO;
import com.braggwealthmgmtcrm.dto.AuditTrailConvertCriteriaDTO;
import com.braggwealthmgmtcrm.service.GenericService;
import com.braggwealthmgmtcrm.dto.common.RequestDTO;
import com.braggwealthmgmtcrm.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface AuditTrailService extends GenericService<AuditTrail, Integer> {

	List<AuditTrail> findAll();

	ResultDTO addAuditTrail(AuditTrailDTO auditTrailDTO, RequestDTO requestDTO);

	ResultDTO updateAuditTrail(AuditTrailDTO auditTrailDTO, RequestDTO requestDTO);

    Page<AuditTrail> getAllAuditTrails(Pageable pageable);

    Page<AuditTrail> getAllAuditTrails(Specification<AuditTrail> spec, Pageable pageable);

	ResponseEntity<AuditTrailPageDTO> getAuditTrails(AuditTrailSearchDTO auditTrailSearchDTO);
	
	List<AuditTrailDTO> convertAuditTrailsToAuditTrailDTOs(List<AuditTrail> auditTrails, AuditTrailConvertCriteriaDTO convertCriteria);

	AuditTrailDTO getAuditTrailDTOById(Integer auditTrailId);







}





