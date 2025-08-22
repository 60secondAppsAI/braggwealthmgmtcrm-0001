package com.braggwealthmgmtcrm.dto;

import java.util.List;
import java.util.Date;
import java.sql.Timestamp;
import java.time.Year;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class ContactLogDTO {

	private Integer contactLogId;

	private Integer clientId;

	private Integer advisorId;

	private Date contactDate;

	private String notes;






}
