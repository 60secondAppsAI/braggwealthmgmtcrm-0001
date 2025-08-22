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

import com.braggwealthmgmtcrm.domain.AuditTrail;
import com.braggwealthmgmtcrm.dto.AuditTrailDTO;
import com.braggwealthmgmtcrm.dto.AuditTrailSearchDTO;
import com.braggwealthmgmtcrm.dto.AuditTrailPageDTO;
import com.braggwealthmgmtcrm.service.AuditTrailService;
import com.braggwealthmgmtcrm.dto.common.RequestDTO;
import com.braggwealthmgmtcrm.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/auditTrail")
@RestController
public class AuditTrailController {

	private final static Logger logger = LoggerFactory.getLogger(AuditTrailController.class);

	@Autowired
	AuditTrailService auditTrailService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<AuditTrail> getAll() {

		List<AuditTrail> auditTrails = auditTrailService.findAll();
		
		return auditTrails;	
	}

	@GetMapping(value = "/{auditTrailId}")
	@ResponseBody
	public AuditTrailDTO getAuditTrail(@PathVariable Integer auditTrailId) {
		
		return (auditTrailService.getAuditTrailDTOById(auditTrailId));
	}

 	@RequestMapping(value = "/addAuditTrail", method = RequestMethod.POST)
	public ResponseEntity<?> addAuditTrail(@RequestBody AuditTrailDTO auditTrailDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = auditTrailService.addAuditTrail(auditTrailDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/auditTrails")
	public ResponseEntity<AuditTrailPageDTO> getAuditTrails(AuditTrailSearchDTO auditTrailSearchDTO) {
 
		return auditTrailService.getAuditTrails(auditTrailSearchDTO);
	}	

	@RequestMapping(value = "/updateAuditTrail", method = RequestMethod.POST)
	public ResponseEntity<?> updateAuditTrail(@RequestBody AuditTrailDTO auditTrailDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = auditTrailService.updateAuditTrail(auditTrailDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}



}
