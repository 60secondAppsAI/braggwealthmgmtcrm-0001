package com.braggwealthmgmtcrm.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.braggwealthmgmtcrm.domain.AccessLog;
import com.braggwealthmgmtcrm.dto.AccessLogDTO;
import com.braggwealthmgmtcrm.dto.AccessLogSearchDTO;
import com.braggwealthmgmtcrm.dto.AccessLogPageDTO;
import com.braggwealthmgmtcrm.dto.AccessLogConvertCriteriaDTO;
import com.braggwealthmgmtcrm.service.GenericService;
import com.braggwealthmgmtcrm.dto.common.RequestDTO;
import com.braggwealthmgmtcrm.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface AccessLogService extends GenericService<AccessLog, Integer> {

	List<AccessLog> findAll();

	ResultDTO addAccessLog(AccessLogDTO accessLogDTO, RequestDTO requestDTO);

	ResultDTO updateAccessLog(AccessLogDTO accessLogDTO, RequestDTO requestDTO);

    Page<AccessLog> getAllAccessLogs(Pageable pageable);

    Page<AccessLog> getAllAccessLogs(Specification<AccessLog> spec, Pageable pageable);

	ResponseEntity<AccessLogPageDTO> getAccessLogs(AccessLogSearchDTO accessLogSearchDTO);
	
	List<AccessLogDTO> convertAccessLogsToAccessLogDTOs(List<AccessLog> accessLogs, AccessLogConvertCriteriaDTO convertCriteria);

	AccessLogDTO getAccessLogDTOById(Integer accessLogId);







}





