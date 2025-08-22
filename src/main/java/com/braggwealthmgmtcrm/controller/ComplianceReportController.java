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

import com.braggwealthmgmtcrm.domain.ComplianceReport;
import com.braggwealthmgmtcrm.dto.ComplianceReportDTO;
import com.braggwealthmgmtcrm.dto.ComplianceReportSearchDTO;
import com.braggwealthmgmtcrm.dto.ComplianceReportPageDTO;
import com.braggwealthmgmtcrm.service.ComplianceReportService;
import com.braggwealthmgmtcrm.dto.common.RequestDTO;
import com.braggwealthmgmtcrm.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/complianceReport")
@RestController
public class ComplianceReportController {

	private final static Logger logger = LoggerFactory.getLogger(ComplianceReportController.class);

	@Autowired
	ComplianceReportService complianceReportService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<ComplianceReport> getAll() {

		List<ComplianceReport> complianceReports = complianceReportService.findAll();
		
		return complianceReports;	
	}

	@GetMapping(value = "/{complianceReportId}")
	@ResponseBody
	public ComplianceReportDTO getComplianceReport(@PathVariable Integer complianceReportId) {
		
		return (complianceReportService.getComplianceReportDTOById(complianceReportId));
	}

 	@RequestMapping(value = "/addComplianceReport", method = RequestMethod.POST)
	public ResponseEntity<?> addComplianceReport(@RequestBody ComplianceReportDTO complianceReportDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = complianceReportService.addComplianceReport(complianceReportDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/complianceReports")
	public ResponseEntity<ComplianceReportPageDTO> getComplianceReports(ComplianceReportSearchDTO complianceReportSearchDTO) {
 
		return complianceReportService.getComplianceReports(complianceReportSearchDTO);
	}	

	@RequestMapping(value = "/updateComplianceReport", method = RequestMethod.POST)
	public ResponseEntity<?> updateComplianceReport(@RequestBody ComplianceReportDTO complianceReportDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = complianceReportService.updateComplianceReport(complianceReportDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}



}
