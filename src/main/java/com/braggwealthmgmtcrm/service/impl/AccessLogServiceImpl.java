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
import com.braggwealthmgmtcrm.dao.AccessLogDAO;
import com.braggwealthmgmtcrm.domain.AccessLog;
import com.braggwealthmgmtcrm.dto.AccessLogDTO;
import com.braggwealthmgmtcrm.dto.AccessLogSearchDTO;
import com.braggwealthmgmtcrm.dto.AccessLogPageDTO;
import com.braggwealthmgmtcrm.dto.AccessLogConvertCriteriaDTO;
import com.braggwealthmgmtcrm.dto.common.RequestDTO;
import com.braggwealthmgmtcrm.dto.common.ResultDTO;
import com.braggwealthmgmtcrm.service.AccessLogService;
import com.braggwealthmgmtcrm.util.ControllerUtils;





@Service
public class AccessLogServiceImpl extends GenericServiceImpl<AccessLog, Integer> implements AccessLogService {

    private final static Logger logger = LoggerFactory.getLogger(AccessLogServiceImpl.class);

	@Autowired
	AccessLogDAO accessLogDao;

	


	@Override
	public GenericDAO<AccessLog, Integer> getDAO() {
		return (GenericDAO<AccessLog, Integer>) accessLogDao;
	}
	
	public List<AccessLog> findAll () {
		List<AccessLog> accessLogs = accessLogDao.findAll();
		
		return accessLogs;	
		
	}

	public ResultDTO addAccessLog(AccessLogDTO accessLogDTO, RequestDTO requestDTO) {

		AccessLog accessLog = new AccessLog();

		accessLog.setAccessLogId(accessLogDTO.getAccessLogId());


		accessLog.setUserId(accessLogDTO.getUserId());


		accessLog.setAccessDate(accessLogDTO.getAccessDate());


		accessLog.setActivity(accessLogDTO.getActivity());


		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());

		accessLog = accessLogDao.save(accessLog);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<AccessLog> getAllAccessLogs(Pageable pageable) {
		return accessLogDao.findAll(pageable);
	}

	public Page<AccessLog> getAllAccessLogs(Specification<AccessLog> spec, Pageable pageable) {
		return accessLogDao.findAll(spec, pageable);
	}

	public ResponseEntity<AccessLogPageDTO> getAccessLogs(AccessLogSearchDTO accessLogSearchDTO) {
	
			Integer accessLogId = accessLogSearchDTO.getAccessLogId(); 
 			Integer userId = accessLogSearchDTO.getUserId(); 
   			String activity = accessLogSearchDTO.getActivity(); 
 			String sortBy = accessLogSearchDTO.getSortBy();
			String sortOrder = accessLogSearchDTO.getSortOrder();
			String searchQuery = accessLogSearchDTO.getSearchQuery();
			Integer page = accessLogSearchDTO.getPage();
			Integer size = accessLogSearchDTO.getSize();

	        Specification<AccessLog> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, accessLogId, "accessLogId"); 
			
			spec = ControllerUtils.andIfNecessary(spec, userId, "userId"); 
			
 			
			spec = ControllerUtils.andIfNecessary(spec, activity, "activity"); 
			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

             cb.like(cb.lower(root.get("activity")), "%" + searchQuery.toLowerCase() + "%") 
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

		Page<AccessLog> accessLogs = this.getAllAccessLogs(spec, pageable);
		
		//System.out.println(String.valueOf(accessLogs.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(accessLogs.getTotalPages()));
		
		List<AccessLog> accessLogsList = accessLogs.getContent();
		
		AccessLogConvertCriteriaDTO convertCriteria = new AccessLogConvertCriteriaDTO();
		List<AccessLogDTO> accessLogDTOs = this.convertAccessLogsToAccessLogDTOs(accessLogsList,convertCriteria);
		
		AccessLogPageDTO accessLogPageDTO = new AccessLogPageDTO();
		accessLogPageDTO.setAccessLogs(accessLogDTOs);
		accessLogPageDTO.setTotalElements(accessLogs.getTotalElements());
		return ResponseEntity.ok(accessLogPageDTO);
	}

	public List<AccessLogDTO> convertAccessLogsToAccessLogDTOs(List<AccessLog> accessLogs, AccessLogConvertCriteriaDTO convertCriteria) {
		
		List<AccessLogDTO> accessLogDTOs = new ArrayList<AccessLogDTO>();
		
		for (AccessLog accessLog : accessLogs) {
			accessLogDTOs.add(convertAccessLogToAccessLogDTO(accessLog,convertCriteria));
		}
		
		return accessLogDTOs;

	}
	
	public AccessLogDTO convertAccessLogToAccessLogDTO(AccessLog accessLog, AccessLogConvertCriteriaDTO convertCriteria) {
		
		AccessLogDTO accessLogDTO = new AccessLogDTO();
		
		accessLogDTO.setAccessLogId(accessLog.getAccessLogId());

	
		accessLogDTO.setUserId(accessLog.getUserId());

	
		accessLogDTO.setAccessDate(accessLog.getAccessDate());

	
		accessLogDTO.setActivity(accessLog.getActivity());

	

		
		return accessLogDTO;
	}

	public ResultDTO updateAccessLog(AccessLogDTO accessLogDTO, RequestDTO requestDTO) {
		
		AccessLog accessLog = accessLogDao.getById(accessLogDTO.getAccessLogId());

		accessLog.setAccessLogId(ControllerUtils.setValue(accessLog.getAccessLogId(), accessLogDTO.getAccessLogId()));

		accessLog.setUserId(ControllerUtils.setValue(accessLog.getUserId(), accessLogDTO.getUserId()));

		accessLog.setAccessDate(ControllerUtils.setValue(accessLog.getAccessDate(), accessLogDTO.getAccessDate()));

		accessLog.setActivity(ControllerUtils.setValue(accessLog.getActivity(), accessLogDTO.getActivity()));



        accessLog = accessLogDao.save(accessLog);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public AccessLogDTO getAccessLogDTOById(Integer accessLogId) {
	
		AccessLog accessLog = accessLogDao.getById(accessLogId);
			
		
		AccessLogConvertCriteriaDTO convertCriteria = new AccessLogConvertCriteriaDTO();
		return(this.convertAccessLogToAccessLogDTO(accessLog,convertCriteria));
	}







}
