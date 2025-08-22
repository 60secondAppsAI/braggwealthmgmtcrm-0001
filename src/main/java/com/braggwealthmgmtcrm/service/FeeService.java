package com.braggwealthmgmtcrm.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.braggwealthmgmtcrm.domain.Fee;
import com.braggwealthmgmtcrm.dto.FeeDTO;
import com.braggwealthmgmtcrm.dto.FeeSearchDTO;
import com.braggwealthmgmtcrm.dto.FeePageDTO;
import com.braggwealthmgmtcrm.dto.FeeConvertCriteriaDTO;
import com.braggwealthmgmtcrm.service.GenericService;
import com.braggwealthmgmtcrm.dto.common.RequestDTO;
import com.braggwealthmgmtcrm.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface FeeService extends GenericService<Fee, Integer> {

	List<Fee> findAll();

	ResultDTO addFee(FeeDTO feeDTO, RequestDTO requestDTO);

	ResultDTO updateFee(FeeDTO feeDTO, RequestDTO requestDTO);

    Page<Fee> getAllFees(Pageable pageable);

    Page<Fee> getAllFees(Specification<Fee> spec, Pageable pageable);

	ResponseEntity<FeePageDTO> getFees(FeeSearchDTO feeSearchDTO);
	
	List<FeeDTO> convertFeesToFeeDTOs(List<Fee> fees, FeeConvertCriteriaDTO convertCriteria);

	FeeDTO getFeeDTOById(Integer feeId);







}





