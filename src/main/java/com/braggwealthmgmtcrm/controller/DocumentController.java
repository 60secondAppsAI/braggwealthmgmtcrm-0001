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

import com.braggwealthmgmtcrm.domain.Document;
import com.braggwealthmgmtcrm.dto.DocumentDTO;
import com.braggwealthmgmtcrm.dto.DocumentSearchDTO;
import com.braggwealthmgmtcrm.dto.DocumentPageDTO;
import com.braggwealthmgmtcrm.service.DocumentService;
import com.braggwealthmgmtcrm.dto.common.RequestDTO;
import com.braggwealthmgmtcrm.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/document")
@RestController
public class DocumentController {

	private final static Logger logger = LoggerFactory.getLogger(DocumentController.class);

	@Autowired
	DocumentService documentService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<Document> getAll() {

		List<Document> documents = documentService.findAll();
		
		return documents;	
	}

	@GetMapping(value = "/{documentId}")
	@ResponseBody
	public DocumentDTO getDocument(@PathVariable Integer documentId) {
		
		return (documentService.getDocumentDTOById(documentId));
	}

 	@RequestMapping(value = "/addDocument", method = RequestMethod.POST)
	public ResponseEntity<?> addDocument(@RequestBody DocumentDTO documentDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = documentService.addDocument(documentDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/documents")
	public ResponseEntity<DocumentPageDTO> getDocuments(DocumentSearchDTO documentSearchDTO) {
 
		return documentService.getDocuments(documentSearchDTO);
	}	

	@RequestMapping(value = "/updateDocument", method = RequestMethod.POST)
	public ResponseEntity<?> updateDocument(@RequestBody DocumentDTO documentDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = documentService.updateDocument(documentDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}



}
