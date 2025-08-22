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
import com.braggwealthmgmtcrm.dao.ContactLogDAO;
import com.braggwealthmgmtcrm.domain.ContactLog;
import com.braggwealthmgmtcrm.dto.ContactLogDTO;
import com.braggwealthmgmtcrm.dto.ContactLogSearchDTO;
import com.braggwealthmgmtcrm.dto.ContactLogPageDTO;
import com.braggwealthmgmtcrm.dto.ContactLogConvertCriteriaDTO;
import com.braggwealthmgmtcrm.dto.common.RequestDTO;
import com.braggwealthmgmtcrm.dto.common.ResultDTO;
import com.braggwealthmgmtcrm.service.ContactLogService;
import com.braggwealthmgmtcrm.util.ControllerUtils;





@Service
public class ContactLogServiceImpl extends GenericServiceImpl<ContactLog, Integer> implements ContactLogService {

    private final static Logger logger = LoggerFactory.getLogger(ContactLogServiceImpl.class);

	@Autowired
	ContactLogDAO contactLogDao;

	


	@Override
	public GenericDAO<ContactLog, Integer> getDAO() {
		return (GenericDAO<ContactLog, Integer>) contactLogDao;
	}
	
	public List<ContactLog> findAll () {
		List<ContactLog> contactLogs = contactLogDao.findAll();
		
		return contactLogs;	
		
	}

	public ResultDTO addContactLog(ContactLogDTO contactLogDTO, RequestDTO requestDTO) {

		ContactLog contactLog = new ContactLog();

		contactLog.setContactLogId(contactLogDTO.getContactLogId());


		contactLog.setClientId(contactLogDTO.getClientId());


		contactLog.setAdvisorId(contactLogDTO.getAdvisorId());


		contactLog.setContactDate(contactLogDTO.getContactDate());


		contactLog.setNotes(contactLogDTO.getNotes());


		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());

		contactLog = contactLogDao.save(contactLog);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<ContactLog> getAllContactLogs(Pageable pageable) {
		return contactLogDao.findAll(pageable);
	}

	public Page<ContactLog> getAllContactLogs(Specification<ContactLog> spec, Pageable pageable) {
		return contactLogDao.findAll(spec, pageable);
	}

	public ResponseEntity<ContactLogPageDTO> getContactLogs(ContactLogSearchDTO contactLogSearchDTO) {
	
			Integer contactLogId = contactLogSearchDTO.getContactLogId(); 
 			Integer clientId = contactLogSearchDTO.getClientId(); 
 			Integer advisorId = contactLogSearchDTO.getAdvisorId(); 
   			String notes = contactLogSearchDTO.getNotes(); 
 			String sortBy = contactLogSearchDTO.getSortBy();
			String sortOrder = contactLogSearchDTO.getSortOrder();
			String searchQuery = contactLogSearchDTO.getSearchQuery();
			Integer page = contactLogSearchDTO.getPage();
			Integer size = contactLogSearchDTO.getSize();

	        Specification<ContactLog> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, contactLogId, "contactLogId"); 
			
			spec = ControllerUtils.andIfNecessary(spec, clientId, "clientId"); 
			
			spec = ControllerUtils.andIfNecessary(spec, advisorId, "advisorId"); 
			
 			
			spec = ControllerUtils.andIfNecessary(spec, notes, "notes"); 
			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

             cb.like(cb.lower(root.get("notes")), "%" + searchQuery.toLowerCase() + "%") 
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

		Page<ContactLog> contactLogs = this.getAllContactLogs(spec, pageable);
		
		//System.out.println(String.valueOf(contactLogs.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(contactLogs.getTotalPages()));
		
		List<ContactLog> contactLogsList = contactLogs.getContent();
		
		ContactLogConvertCriteriaDTO convertCriteria = new ContactLogConvertCriteriaDTO();
		List<ContactLogDTO> contactLogDTOs = this.convertContactLogsToContactLogDTOs(contactLogsList,convertCriteria);
		
		ContactLogPageDTO contactLogPageDTO = new ContactLogPageDTO();
		contactLogPageDTO.setContactLogs(contactLogDTOs);
		contactLogPageDTO.setTotalElements(contactLogs.getTotalElements());
		return ResponseEntity.ok(contactLogPageDTO);
	}

	public List<ContactLogDTO> convertContactLogsToContactLogDTOs(List<ContactLog> contactLogs, ContactLogConvertCriteriaDTO convertCriteria) {
		
		List<ContactLogDTO> contactLogDTOs = new ArrayList<ContactLogDTO>();
		
		for (ContactLog contactLog : contactLogs) {
			contactLogDTOs.add(convertContactLogToContactLogDTO(contactLog,convertCriteria));
		}
		
		return contactLogDTOs;

	}
	
	public ContactLogDTO convertContactLogToContactLogDTO(ContactLog contactLog, ContactLogConvertCriteriaDTO convertCriteria) {
		
		ContactLogDTO contactLogDTO = new ContactLogDTO();
		
		contactLogDTO.setContactLogId(contactLog.getContactLogId());

	
		contactLogDTO.setClientId(contactLog.getClientId());

	
		contactLogDTO.setAdvisorId(contactLog.getAdvisorId());

	
		contactLogDTO.setContactDate(contactLog.getContactDate());

	
		contactLogDTO.setNotes(contactLog.getNotes());

	

		
		return contactLogDTO;
	}

	public ResultDTO updateContactLog(ContactLogDTO contactLogDTO, RequestDTO requestDTO) {
		
		ContactLog contactLog = contactLogDao.getById(contactLogDTO.getContactLogId());

		contactLog.setContactLogId(ControllerUtils.setValue(contactLog.getContactLogId(), contactLogDTO.getContactLogId()));

		contactLog.setClientId(ControllerUtils.setValue(contactLog.getClientId(), contactLogDTO.getClientId()));

		contactLog.setAdvisorId(ControllerUtils.setValue(contactLog.getAdvisorId(), contactLogDTO.getAdvisorId()));

		contactLog.setContactDate(ControllerUtils.setValue(contactLog.getContactDate(), contactLogDTO.getContactDate()));

		contactLog.setNotes(ControllerUtils.setValue(contactLog.getNotes(), contactLogDTO.getNotes()));



        contactLog = contactLogDao.save(contactLog);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public ContactLogDTO getContactLogDTOById(Integer contactLogId) {
	
		ContactLog contactLog = contactLogDao.getById(contactLogId);
			
		
		ContactLogConvertCriteriaDTO convertCriteria = new ContactLogConvertCriteriaDTO();
		return(this.convertContactLogToContactLogDTO(contactLog,convertCriteria));
	}







}
