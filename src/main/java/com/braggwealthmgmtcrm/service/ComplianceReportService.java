package com.braggwealthmgmtcrm.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.braggwealthmgmtcrm.domain.ComplianceReport;
import com.braggwealthmgmtcrm.dto.ComplianceReportDTO;
import com.braggwealthmgmtcrm.dto.ComplianceReportSearchDTO;
import com.braggwealthmgmtcrm.dto.ComplianceReportPageDTO;
import com.braggwealthmgmtcrm.dto.ComplianceReportConvertCriteriaDTO;
import com.braggwealthmgmtcrm.service.GenericService;
import com.braggwealthmgmtcrm.dto.common.RequestDTO;
import com.braggwealthmgmtcrm.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface ComplianceReportService extends GenericService<ComplianceReport, Integer> {

	List<ComplianceReport> findAll();

	ResultDTO addComplianceReport(ComplianceReportDTO complianceReportDTO, RequestDTO requestDTO);

	ResultDTO updateComplianceReport(ComplianceReportDTO complianceReportDTO, RequestDTO requestDTO);

    Page<ComplianceReport> getAllComplianceReports(Pageable pageable);

    Page<ComplianceReport> getAllComplianceReports(Specification<ComplianceReport> spec, Pageable pageable);

	ResponseEntity<ComplianceReportPageDTO> getComplianceReports(ComplianceReportSearchDTO complianceReportSearchDTO);
	
	List<ComplianceReportDTO> convertComplianceReportsToComplianceReportDTOs(List<ComplianceReport> complianceReports, ComplianceReportConvertCriteriaDTO convertCriteria);

	ComplianceReportDTO getComplianceReportDTOById(Integer complianceReportId);







}





