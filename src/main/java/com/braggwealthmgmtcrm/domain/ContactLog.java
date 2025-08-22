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
@Table(name="contact_logs")
@Getter @Setter @NoArgsConstructor
public class ContactLog {

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
  	@Column(name="contact_log_id")
	private Integer contactLogId;
    
  	@Column(name="client_id")
	private Integer clientId;
    
  	@Column(name="advisor_id")
	private Integer advisorId;
    
  	@Column(name="contact_date")
	private Date contactDate;
    
  	@Column(name="notes")
	private String notes;
    
	




}
