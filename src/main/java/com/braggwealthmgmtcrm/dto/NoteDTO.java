package com.braggwealthmgmtcrm.dto;

import java.util.List;
import java.util.Date;
import java.sql.Timestamp;
import java.time.Year;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class NoteDTO {

	private Integer noteId;

	private Integer clientId;

	private String content;

	private Date createdDate;






}
