package com.braggwealthmgmtcrm.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.braggwealthmgmtcrm.domain.ContactLog;
import com.braggwealthmgmtcrm.dto.ContactLogDTO;
import com.braggwealthmgmtcrm.dto.ContactLogSearchDTO;
import com.braggwealthmgmtcrm.dto.ContactLogPageDTO;
import com.braggwealthmgmtcrm.dto.ContactLogConvertCriteriaDTO;
import com.braggwealthmgmtcrm.service.GenericService;
import com.braggwealthmgmtcrm.dto.common.RequestDTO;
import com.braggwealthmgmtcrm.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface ContactLogService extends GenericService<ContactLog, Integer> {

	List<ContactLog> findAll();

	ResultDTO addContactLog(ContactLogDTO contactLogDTO, RequestDTO requestDTO);

	ResultDTO updateContactLog(ContactLogDTO contactLogDTO, RequestDTO requestDTO);

    Page<ContactLog> getAllContactLogs(Pageable pageable);

    Page<ContactLog> getAllContactLogs(Specification<ContactLog> spec, Pageable pageable);

	ResponseEntity<ContactLogPageDTO> getContactLogs(ContactLogSearchDTO contactLogSearchDTO);
	
	List<ContactLogDTO> convertContactLogsToContactLogDTOs(List<ContactLog> contactLogs, ContactLogConvertCriteriaDTO convertCriteria);

	ContactLogDTO getContactLogDTOById(Integer contactLogId);







}





