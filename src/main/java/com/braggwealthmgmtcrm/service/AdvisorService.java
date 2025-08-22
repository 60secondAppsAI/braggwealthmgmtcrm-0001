package com.braggwealthmgmtcrm.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.braggwealthmgmtcrm.domain.Advisor;
import com.braggwealthmgmtcrm.dto.AdvisorDTO;
import com.braggwealthmgmtcrm.dto.AdvisorSearchDTO;
import com.braggwealthmgmtcrm.dto.AdvisorPageDTO;
import com.braggwealthmgmtcrm.dto.AdvisorConvertCriteriaDTO;
import com.braggwealthmgmtcrm.service.GenericService;
import com.braggwealthmgmtcrm.dto.common.RequestDTO;
import com.braggwealthmgmtcrm.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface AdvisorService extends GenericService<Advisor, Integer> {

	List<Advisor> findAll();

	ResultDTO addAdvisor(AdvisorDTO advisorDTO, RequestDTO requestDTO);

	ResultDTO updateAdvisor(AdvisorDTO advisorDTO, RequestDTO requestDTO);

    Page<Advisor> getAllAdvisors(Pageable pageable);

    Page<Advisor> getAllAdvisors(Specification<Advisor> spec, Pageable pageable);

	ResponseEntity<AdvisorPageDTO> getAdvisors(AdvisorSearchDTO advisorSearchDTO);
	
	List<AdvisorDTO> convertAdvisorsToAdvisorDTOs(List<Advisor> advisors, AdvisorConvertCriteriaDTO convertCriteria);

	AdvisorDTO getAdvisorDTOById(Integer advisorId);







}





