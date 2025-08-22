package com.braggwealthmgmtcrm.dto;

import java.util.List;
import java.util.Date;
import java.sql.Timestamp;
import java.time.Year;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class TaskDTO {

	private Integer taskId;

	private Integer advisorId;

	private String description;

	private Date dueDate;






}
