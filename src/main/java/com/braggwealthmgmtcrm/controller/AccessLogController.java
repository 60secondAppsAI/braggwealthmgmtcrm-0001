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

import com.braggwealthmgmtcrm.domain.AccessLog;
import com.braggwealthmgmtcrm.dto.AccessLogDTO;
import com.braggwealthmgmtcrm.dto.AccessLogSearchDTO;
import com.braggwealthmgmtcrm.dto.AccessLogPageDTO;
import com.braggwealthmgmtcrm.service.AccessLogService;
import com.braggwealthmgmtcrm.dto.common.RequestDTO;
import com.braggwealthmgmtcrm.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/accessLog")
@RestController
public class AccessLogController {

	private final static Logger logger = LoggerFactory.getLogger(AccessLogController.class);

	@Autowired
	AccessLogService accessLogService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<AccessLog> getAll() {

		List<AccessLog> accessLogs = accessLogService.findAll();
		
		return accessLogs;	
	}

	@GetMapping(value = "/{accessLogId}")
	@ResponseBody
	public AccessLogDTO getAccessLog(@PathVariable Integer accessLogId) {
		
		return (accessLogService.getAccessLogDTOById(accessLogId));
	}

 	@RequestMapping(value = "/addAccessLog", method = RequestMethod.POST)
	public ResponseEntity<?> addAccessLog(@RequestBody AccessLogDTO accessLogDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = accessLogService.addAccessLog(accessLogDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/accessLogs")
	public ResponseEntity<AccessLogPageDTO> getAccessLogs(AccessLogSearchDTO accessLogSearchDTO) {
 
		return accessLogService.getAccessLogs(accessLogSearchDTO);
	}	

	@RequestMapping(value = "/updateAccessLog", method = RequestMethod.POST)
	public ResponseEntity<?> updateAccessLog(@RequestBody AccessLogDTO accessLogDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = accessLogService.updateAccessLog(accessLogDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}



}
