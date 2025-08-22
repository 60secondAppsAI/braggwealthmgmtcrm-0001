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
@Table(name="audit_trails")
@Getter @Setter @NoArgsConstructor
public class AuditTrail {

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
  	@Column(name="audit_trail_id")
	private Integer auditTrailId;
    
  	@Column(name="user_id")
	private Integer userId;
    
  	@Column(name="action")
	private String action;
    
  	@Column(name="action_date")
	private Date actionDate;
    
	




}
