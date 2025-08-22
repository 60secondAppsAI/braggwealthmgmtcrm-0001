package com.braggwealthmgmtcrm.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.braggwealthmgmtcrm.domain.Document;
import com.braggwealthmgmtcrm.dto.DocumentDTO;
import com.braggwealthmgmtcrm.dto.DocumentSearchDTO;
import com.braggwealthmgmtcrm.dto.DocumentPageDTO;
import com.braggwealthmgmtcrm.dto.DocumentConvertCriteriaDTO;
import com.braggwealthmgmtcrm.service.GenericService;
import com.braggwealthmgmtcrm.dto.common.RequestDTO;
import com.braggwealthmgmtcrm.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface DocumentService extends GenericService<Document, Integer> {

	List<Document> findAll();

	ResultDTO addDocument(DocumentDTO documentDTO, RequestDTO requestDTO);

	ResultDTO updateDocument(DocumentDTO documentDTO, RequestDTO requestDTO);

    Page<Document> getAllDocuments(Pageable pageable);

    Page<Document> getAllDocuments(Specification<Document> spec, Pageable pageable);

	ResponseEntity<DocumentPageDTO> getDocuments(DocumentSearchDTO documentSearchDTO);
	
	List<DocumentDTO> convertDocumentsToDocumentDTOs(List<Document> documents, DocumentConvertCriteriaDTO convertCriteria);

	DocumentDTO getDocumentDTOById(Integer documentId);







}





