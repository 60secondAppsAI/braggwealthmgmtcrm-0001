package com.braggwealthmgmtcrm.controller;

import java.io.IOException;
import java.text.MessageFormat;
import java.util.List;
import java.util.ArrayList;


import com.braggwealthmgmtcrm.util.Util;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.sql.Timestamp;
import java.util.Date;

import com.braggwealthmgmtcrm.domain.ContactLog;
import com.braggwealthmgmtcrm.dto.ContactLogDTO;
import com.braggwealthmgmtcrm.dto.ContactLogSearchDTO;
import com.braggwealthmgmtcrm.dto.ContactLogPageDTO;
import com.braggwealthmgmtcrm.service.ContactLogService;
import com.braggwealthmgmtcrm.dto.common.RequestDTO;
import com.braggwealthmgmtcrm.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/contactLog")
@RestController
public class ContactLogController {

	private final static Logger logger = LoggerFactory.getLogger(ContactLogController.class);

	@Autowired
	ContactLogService contactLogService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<ContactLog> getAll() {

		List<ContactLog> contactLogs = contactLogService.findAll();
		
		return contactLogs;	
	}

	@GetMapping(value = "/{contactLogId}")
	@ResponseBody
	public ContactLogDTO getContactLog(@PathVariable Integer contactLogId) {
		
		return (contactLogService.getContactLogDTOById(contactLogId));
	}

 	@RequestMapping(value = "/addContactLog", method = RequestMethod.POST)
	public ResponseEntity<?> addContactLog(@RequestBody ContactLogDTO contactLogDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = contactLogService.addContactLog(contactLogDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/contactLogs")
	public ResponseEntity<ContactLogPageDTO> getContactLogs(ContactLogSearchDTO contactLogSearchDTO) {
 
		return contactLogService.getContactLogs(contactLogSearchDTO);
	}	

	@RequestMapping(value = "/updateContactLog", method = RequestMethod.POST)
	public ResponseEntity<?> updateContactLog(@RequestBody ContactLogDTO contactLogDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = contactLogService.updateContactLog(contactLogDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}



}
