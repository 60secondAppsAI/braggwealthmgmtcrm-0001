package com.braggwealthmgmtcrm.dto;

import java.util.List;
import java.util.Date;
import java.sql.Timestamp;
import java.time.Year;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class AuditTrailDTO {

	private Integer auditTrailId;

	private Integer userId;

	private String action;

	private Date actionDate;






}
