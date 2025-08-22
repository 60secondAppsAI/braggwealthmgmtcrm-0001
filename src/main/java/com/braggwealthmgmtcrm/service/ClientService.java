package com.braggwealthmgmtcrm.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.braggwealthmgmtcrm.domain.Client;
import com.braggwealthmgmtcrm.dto.ClientDTO;
import com.braggwealthmgmtcrm.dto.ClientSearchDTO;
import com.braggwealthmgmtcrm.dto.ClientPageDTO;
import com.braggwealthmgmtcrm.dto.ClientConvertCriteriaDTO;
import com.braggwealthmgmtcrm.service.GenericService;
import com.braggwealthmgmtcrm.dto.common.RequestDTO;
import com.braggwealthmgmtcrm.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface ClientService extends GenericService<Client, Integer> {

	List<Client> findAll();

	ResultDTO addClient(ClientDTO clientDTO, RequestDTO requestDTO);

	ResultDTO updateClient(ClientDTO clientDTO, RequestDTO requestDTO);

    Page<Client> getAllClients(Pageable pageable);

    Page<Client> getAllClients(Specification<Client> spec, Pageable pageable);

	ResponseEntity<ClientPageDTO> getClients(ClientSearchDTO clientSearchDTO);
	
	List<ClientDTO> convertClientsToClientDTOs(List<Client> clients, ClientConvertCriteriaDTO convertCriteria);

	ClientDTO getClientDTOById(Integer clientId);







}





