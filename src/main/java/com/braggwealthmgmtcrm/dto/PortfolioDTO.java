package com.braggwealthmgmtcrm.dto;

import java.util.List;
import java.util.Date;
import java.sql.Timestamp;
import java.time.Year;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class PortfolioDTO {

	private Integer portfolioId;

	private Integer clientId;

	private Integer advisorId;

	private double totalValue;

	private String riskLevel;






}
