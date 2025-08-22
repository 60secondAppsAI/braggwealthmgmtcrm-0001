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

import com.braggwealthmgmtcrm.domain.Portfolio;
import com.braggwealthmgmtcrm.dto.PortfolioDTO;
import com.braggwealthmgmtcrm.dto.PortfolioSearchDTO;
import com.braggwealthmgmtcrm.dto.PortfolioPageDTO;
import com.braggwealthmgmtcrm.service.PortfolioService;
import com.braggwealthmgmtcrm.dto.common.RequestDTO;
import com.braggwealthmgmtcrm.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/portfolio")
@RestController
public class PortfolioController {

	private final static Logger logger = LoggerFactory.getLogger(PortfolioController.class);

	@Autowired
	PortfolioService portfolioService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<Portfolio> getAll() {

		List<Portfolio> portfolios = portfolioService.findAll();
		
		return portfolios;	
	}

	@GetMapping(value = "/{portfolioId}")
	@ResponseBody
	public PortfolioDTO getPortfolio(@PathVariable Integer portfolioId) {
		
		return (portfolioService.getPortfolioDTOById(portfolioId));
	}

 	@RequestMapping(value = "/addPortfolio", method = RequestMethod.POST)
	public ResponseEntity<?> addPortfolio(@RequestBody PortfolioDTO portfolioDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = portfolioService.addPortfolio(portfolioDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/portfolios")
	public ResponseEntity<PortfolioPageDTO> getPortfolios(PortfolioSearchDTO portfolioSearchDTO) {
 
		return portfolioService.getPortfolios(portfolioSearchDTO);
	}	

	@RequestMapping(value = "/updatePortfolio", method = RequestMethod.POST)
	public ResponseEntity<?> updatePortfolio(@RequestBody PortfolioDTO portfolioDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = portfolioService.updatePortfolio(portfolioDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}



}
