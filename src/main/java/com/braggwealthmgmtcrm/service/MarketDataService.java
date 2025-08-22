package com.braggwealthmgmtcrm.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.braggwealthmgmtcrm.domain.MarketData;
import com.braggwealthmgmtcrm.dto.MarketDataDTO;
import com.braggwealthmgmtcrm.dto.MarketDataSearchDTO;
import com.braggwealthmgmtcrm.dto.MarketDataPageDTO;
import com.braggwealthmgmtcrm.dto.MarketDataConvertCriteriaDTO;
import com.braggwealthmgmtcrm.service.GenericService;
import com.braggwealthmgmtcrm.dto.common.RequestDTO;
import com.braggwealthmgmtcrm.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface MarketDataService extends GenericService<MarketData, Integer> {

	List<MarketData> findAll();

	ResultDTO addMarketData(MarketDataDTO marketDataDTO, RequestDTO requestDTO);

	ResultDTO updateMarketData(MarketDataDTO marketDataDTO, RequestDTO requestDTO);

    Page<MarketData> getAllMarketDatas(Pageable pageable);

    Page<MarketData> getAllMarketDatas(Specification<MarketData> spec, Pageable pageable);

	ResponseEntity<MarketDataPageDTO> getMarketDatas(MarketDataSearchDTO marketDataSearchDTO);
	
	List<MarketDataDTO> convertMarketDatasToMarketDataDTOs(List<MarketData> marketDatas, MarketDataConvertCriteriaDTO convertCriteria);

	MarketDataDTO getMarketDataDTOById(Integer marketDataId);







}





