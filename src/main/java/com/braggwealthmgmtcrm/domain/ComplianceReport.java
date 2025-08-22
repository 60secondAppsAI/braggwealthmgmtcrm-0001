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
@Table(name="compliance_reports")
@Getter @Setter @NoArgsConstructor
public class ComplianceReport {

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
  	@Column(name="compliance_report_id")
	private Integer complianceReportId;
    
  	@Column(name="client_id")
	private Integer clientId;
    
  	@Column(name="date")
	private Date date;
    
  	@Column(name="status")
	private String status;
    
	




}
