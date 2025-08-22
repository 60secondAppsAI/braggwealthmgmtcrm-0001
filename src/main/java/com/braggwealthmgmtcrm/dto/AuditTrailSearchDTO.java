package com.braggwealthmgmtcrm.dto;

import java.sql.Timestamp;
import java.time.Year;
import java.sql.Date;

import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class AuditTrailSearchDTO {

	private Integer page = 0;
	private Integer size;
	private String sortBy;
	private String sortOrder;
	private String searchQuery;

	private Integer auditTrailId;
	
	private Integer userId;
	
	private String action;
	
	private Date actionDate;
	
}
