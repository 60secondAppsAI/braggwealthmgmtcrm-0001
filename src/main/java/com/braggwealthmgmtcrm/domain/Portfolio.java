package com.braggwealthmgmtcrm.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.util.Date;
import java.util.List;
import java.sql.Timestamp;
import java.time.Year;
import jakarta.persistence.Transient;



@Entity
@Table(name="portfolios")
@Getter @Setter @NoArgsConstructor
public class Portfolio {

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
  	@Column(name="portfolio_id")
	private Integer portfolioId;
    
  	@Column(name="client_id")
	private Integer clientId;
    
  	@Column(name="advisor_id")
	private Integer advisorId;
    
  	@Column(name="total_value")
	private double totalValue;
    
  	@Column(name="risk_level")
	private String riskLevel;
    
	




}
