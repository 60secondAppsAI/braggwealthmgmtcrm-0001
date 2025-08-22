package com.braggwealthmgmtcrm.dto;

import java.util.List;
import java.util.Date;
import java.sql.Timestamp;
import java.time.Year;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class GoalDTO {

	private Integer goalId;

	private Integer clientId;

	private String description;

	private Date targetDate;

	private double progress;






}
