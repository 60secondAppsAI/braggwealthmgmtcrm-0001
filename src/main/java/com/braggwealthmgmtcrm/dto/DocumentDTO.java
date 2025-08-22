package com.braggwealthmgmtcrm.dto;

import java.util.List;
import java.util.Date;
import java.sql.Timestamp;
import java.time.Year;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class DocumentDTO {

	private Integer documentId;

	private Integer clientId;

	private String title;

	private Date uploadDate;






}
