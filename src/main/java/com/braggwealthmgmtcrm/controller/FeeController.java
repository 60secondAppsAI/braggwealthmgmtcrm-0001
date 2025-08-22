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

import com.braggwealthmgmtcrm.domain.Fee;
import com.braggwealthmgmtcrm.dto.FeeDTO;
import com.braggwealthmgmtcrm.dto.FeeSearchDTO;
import com.braggwealthmgmtcrm.dto.FeePageDTO;
import com.braggwealthmgmtcrm.service.FeeService;
import com.braggwealthmgmtcrm.dto.common.RequestDTO;
import com.braggwealthmgmtcrm.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/fee")
@RestController
public class FeeController {

	private final static Logger logger = LoggerFactory.getLogger(FeeController.class);

	@Autowired
	FeeService feeService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<Fee> getAll() {

		List<Fee> fees = feeService.findAll();
		
		return fees;	
	}

	@GetMapping(value = "/{feeId}")
	@ResponseBody
	public FeeDTO getFee(@PathVariable Integer feeId) {
		
		return (feeService.getFeeDTOById(feeId));
	}

 	@RequestMapping(value = "/addFee", method = RequestMethod.POST)
	public ResponseEntity<?> addFee(@RequestBody FeeDTO feeDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = feeService.addFee(feeDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/fees")
	public ResponseEntity<FeePageDTO> getFees(FeeSearchDTO feeSearchDTO) {
 
		return feeService.getFees(feeSearchDTO);
	}	

	@RequestMapping(value = "/updateFee", method = RequestMethod.POST)
	public ResponseEntity<?> updateFee(@RequestBody FeeDTO feeDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = feeService.updateFee(feeDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}



}
