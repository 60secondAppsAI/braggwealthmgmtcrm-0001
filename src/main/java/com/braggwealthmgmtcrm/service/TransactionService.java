package com.braggwealthmgmtcrm.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.braggwealthmgmtcrm.domain.Transaction;
import com.braggwealthmgmtcrm.dto.TransactionDTO;
import com.braggwealthmgmtcrm.dto.TransactionSearchDTO;
import com.braggwealthmgmtcrm.dto.TransactionPageDTO;
import com.braggwealthmgmtcrm.dto.TransactionConvertCriteriaDTO;
import com.braggwealthmgmtcrm.service.GenericService;
import com.braggwealthmgmtcrm.dto.common.RequestDTO;
import com.braggwealthmgmtcrm.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface TransactionService extends GenericService<Transaction, Integer> {

	List<Transaction> findAll();

	ResultDTO addTransaction(TransactionDTO transactionDTO, RequestDTO requestDTO);

	ResultDTO updateTransaction(TransactionDTO transactionDTO, RequestDTO requestDTO);

    Page<Transaction> getAllTransactions(Pageable pageable);

    Page<Transaction> getAllTransactions(Specification<Transaction> spec, Pageable pageable);

	ResponseEntity<TransactionPageDTO> getTransactions(TransactionSearchDTO transactionSearchDTO);
	
	List<TransactionDTO> convertTransactionsToTransactionDTOs(List<Transaction> transactions, TransactionConvertCriteriaDTO convertCriteria);

	TransactionDTO getTransactionDTOById(Integer transactionId);







}





