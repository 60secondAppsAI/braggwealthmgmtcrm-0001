package com.braggwealthmgmtcrm.service.impl;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;
import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;



import com.braggwealthmgmtcrm.dao.GenericDAO;
import com.braggwealthmgmtcrm.service.GenericService;
import com.braggwealthmgmtcrm.service.impl.GenericServiceImpl;
import com.braggwealthmgmtcrm.dao.ClientDAO;
import com.braggwealthmgmtcrm.domain.Client;
import com.braggwealthmgmtcrm.dto.ClientDTO;
import com.braggwealthmgmtcrm.dto.ClientSearchDTO;
import com.braggwealthmgmtcrm.dto.ClientPageDTO;
import com.braggwealthmgmtcrm.dto.ClientConvertCriteriaDTO;
import com.braggwealthmgmtcrm.dto.common.RequestDTO;
import com.braggwealthmgmtcrm.dto.common.ResultDTO;
import com.braggwealthmgmtcrm.service.ClientService;
import com.braggwealthmgmtcrm.util.ControllerUtils;





@Service
public class ClientServiceImpl extends GenericServiceImpl<Client, Integer> implements ClientService {

    private final static Logger logger = LoggerFactory.getLogger(ClientServiceImpl.class);

	@Autowired
	ClientDAO clientDao;

	


	@Override
	public GenericDAO<Client, Integer> getDAO() {
		return (GenericDAO<Client, Integer>) clientDao;
	}
	
	public List<Client> findAll () {
		List<Client> clients = clientDao.findAll();
		
		return clients;	
		
	}

	public ResultDTO addClient(ClientDTO clientDTO, RequestDTO requestDTO) {

		Client client = new Client();

		client.setClientId(clientDTO.getClientId());


		client.setFirstName(clientDTO.getFirstName());


		client.setLastName(clientDTO.getLastName());


		client.setEmail(clientDTO.getEmail());


		client.setPhone(clientDTO.getPhone());


		client.setAddress(clientDTO.getAddress());


		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());

		client = clientDao.save(client);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<Client> getAllClients(Pageable pageable) {
		return clientDao.findAll(pageable);
	}

	public Page<Client> getAllClients(Specification<Client> spec, Pageable pageable) {
		return clientDao.findAll(spec, pageable);
	}

	public ResponseEntity<ClientPageDTO> getClients(ClientSearchDTO clientSearchDTO) {
	
			Integer clientId = clientSearchDTO.getClientId(); 
 			String firstName = clientSearchDTO.getFirstName(); 
 			String lastName = clientSearchDTO.getLastName(); 
 			String email = clientSearchDTO.getEmail(); 
 			String phone = clientSearchDTO.getPhone(); 
 			String address = clientSearchDTO.getAddress(); 
 			String sortBy = clientSearchDTO.getSortBy();
			String sortOrder = clientSearchDTO.getSortOrder();
			String searchQuery = clientSearchDTO.getSearchQuery();
			Integer page = clientSearchDTO.getPage();
			Integer size = clientSearchDTO.getSize();

	        Specification<Client> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, clientId, "clientId"); 
			
			spec = ControllerUtils.andIfNecessary(spec, firstName, "firstName"); 
			
			spec = ControllerUtils.andIfNecessary(spec, lastName, "lastName"); 
			
			spec = ControllerUtils.andIfNecessary(spec, email, "email"); 
			
			spec = ControllerUtils.andIfNecessary(spec, phone, "phone"); 
			
			spec = ControllerUtils.andIfNecessary(spec, address, "address"); 
			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

             cb.like(cb.lower(root.get("firstName")), "%" + searchQuery.toLowerCase() + "%") 
             , cb.like(cb.lower(root.get("lastName")), "%" + searchQuery.toLowerCase() + "%") 
             , cb.like(cb.lower(root.get("email")), "%" + searchQuery.toLowerCase() + "%") 
             , cb.like(cb.lower(root.get("phone")), "%" + searchQuery.toLowerCase() + "%") 
             , cb.like(cb.lower(root.get("address")), "%" + searchQuery.toLowerCase() + "%") 
		));}
		
		Sort sort = Sort.unsorted();
		if (sortBy != null && !sortBy.isEmpty() && sortOrder != null && !sortOrder.isEmpty()) {
			if (sortOrder.equalsIgnoreCase("asc")) {
				sort = Sort.by(sortBy).ascending();
			} else if (sortOrder.equalsIgnoreCase("desc")) {
				sort = Sort.by(sortBy).descending();
			}
		}
		Pageable pageable = PageRequest.of(page, size, sort);

		Page<Client> clients = this.getAllClients(spec, pageable);
		
		//System.out.println(String.valueOf(clients.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(clients.getTotalPages()));
		
		List<Client> clientsList = clients.getContent();
		
		ClientConvertCriteriaDTO convertCriteria = new ClientConvertCriteriaDTO();
		List<ClientDTO> clientDTOs = this.convertClientsToClientDTOs(clientsList,convertCriteria);
		
		ClientPageDTO clientPageDTO = new ClientPageDTO();
		clientPageDTO.setClients(clientDTOs);
		clientPageDTO.setTotalElements(clients.getTotalElements());
		return ResponseEntity.ok(clientPageDTO);
	}

	public List<ClientDTO> convertClientsToClientDTOs(List<Client> clients, ClientConvertCriteriaDTO convertCriteria) {
		
		List<ClientDTO> clientDTOs = new ArrayList<ClientDTO>();
		
		for (Client client : clients) {
			clientDTOs.add(convertClientToClientDTO(client,convertCriteria));
		}
		
		return clientDTOs;

	}
	
	public ClientDTO convertClientToClientDTO(Client client, ClientConvertCriteriaDTO convertCriteria) {
		
		ClientDTO clientDTO = new ClientDTO();
		
		clientDTO.setClientId(client.getClientId());

	
		clientDTO.setFirstName(client.getFirstName());

	
		clientDTO.setLastName(client.getLastName());

	
		clientDTO.setEmail(client.getEmail());

	
		clientDTO.setPhone(client.getPhone());

	
		clientDTO.setAddress(client.getAddress());

	

		
		return clientDTO;
	}

	public ResultDTO updateClient(ClientDTO clientDTO, RequestDTO requestDTO) {
		
		Client client = clientDao.getById(clientDTO.getClientId());

		client.setClientId(ControllerUtils.setValue(client.getClientId(), clientDTO.getClientId()));

		client.setFirstName(ControllerUtils.setValue(client.getFirstName(), clientDTO.getFirstName()));

		client.setLastName(ControllerUtils.setValue(client.getLastName(), clientDTO.getLastName()));

		client.setEmail(ControllerUtils.setValue(client.getEmail(), clientDTO.getEmail()));

		client.setPhone(ControllerUtils.setValue(client.getPhone(), clientDTO.getPhone()));

		client.setAddress(ControllerUtils.setValue(client.getAddress(), clientDTO.getAddress()));



        client = clientDao.save(client);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public ClientDTO getClientDTOById(Integer clientId) {
	
		Client client = clientDao.getById(clientId);
			
		
		ClientConvertCriteriaDTO convertCriteria = new ClientConvertCriteriaDTO();
		return(this.convertClientToClientDTO(client,convertCriteria));
	}







}
