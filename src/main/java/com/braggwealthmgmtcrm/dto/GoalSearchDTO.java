package com.braggwealthmgmtcrm.dto;

import java.sql.Timestamp;
import java.time.Year;
import java.sql.Date;

import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class GoalSearchDTO {

	private Integer page = 0;
	private Integer size;
	private String sortBy;
	private String sortOrder;
	private String searchQuery;

	private Integer goalId;
	
	private Integer clientId;
	
	private String description;
	
	private Date targetDate;
	
	private double progress;
	
}
