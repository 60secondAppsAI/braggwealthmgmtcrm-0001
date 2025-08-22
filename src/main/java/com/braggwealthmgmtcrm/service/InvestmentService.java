package com.braggwealthmgmtcrm.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.braggwealthmgmtcrm.domain.Investment;
import com.braggwealthmgmtcrm.dto.InvestmentDTO;
import com.braggwealthmgmtcrm.dto.InvestmentSearchDTO;
import com.braggwealthmgmtcrm.dto.InvestmentPageDTO;
import com.braggwealthmgmtcrm.dto.InvestmentConvertCriteriaDTO;
import com.braggwealthmgmtcrm.service.GenericService;
import com.braggwealthmgmtcrm.dto.common.RequestDTO;
import com.braggwealthmgmtcrm.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface InvestmentService extends GenericService<Investment, Integer> {

	List<Investment> findAll();

	ResultDTO addInvestment(InvestmentDTO investmentDTO, RequestDTO requestDTO);

	ResultDTO updateInvestment(InvestmentDTO investmentDTO, RequestDTO requestDTO);

    Page<Investment> getAllInvestments(Pageable pageable);

    Page<Investment> getAllInvestments(Specification<Investment> spec, Pageable pageable);

	ResponseEntity<InvestmentPageDTO> getInvestments(InvestmentSearchDTO investmentSearchDTO);
	
	List<InvestmentDTO> convertInvestmentsToInvestmentDTOs(List<Investment> investments, InvestmentConvertCriteriaDTO convertCriteria);

	InvestmentDTO getInvestmentDTOById(Integer investmentId);







}





