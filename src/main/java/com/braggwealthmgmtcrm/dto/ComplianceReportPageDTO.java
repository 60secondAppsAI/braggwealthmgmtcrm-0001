package com.braggwealthmgmtcrm.dto;

import java.util.List;

import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class ComplianceReportPageDTO {

	private Integer page = 0;
	private Long totalElements = 0L;

	private List<ComplianceReportDTO> complianceReports;
}





