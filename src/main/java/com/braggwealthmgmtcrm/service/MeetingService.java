package com.braggwealthmgmtcrm.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.braggwealthmgmtcrm.domain.Meeting;
import com.braggwealthmgmtcrm.dto.MeetingDTO;
import com.braggwealthmgmtcrm.dto.MeetingSearchDTO;
import com.braggwealthmgmtcrm.dto.MeetingPageDTO;
import com.braggwealthmgmtcrm.dto.MeetingConvertCriteriaDTO;
import com.braggwealthmgmtcrm.service.GenericService;
import com.braggwealthmgmtcrm.dto.common.RequestDTO;
import com.braggwealthmgmtcrm.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface MeetingService extends GenericService<Meeting, Integer> {

	List<Meeting> findAll();

	ResultDTO addMeeting(MeetingDTO meetingDTO, RequestDTO requestDTO);

	ResultDTO updateMeeting(MeetingDTO meetingDTO, RequestDTO requestDTO);

    Page<Meeting> getAllMeetings(Pageable pageable);

    Page<Meeting> getAllMeetings(Specification<Meeting> spec, Pageable pageable);

	ResponseEntity<MeetingPageDTO> getMeetings(MeetingSearchDTO meetingSearchDTO);
	
	List<MeetingDTO> convertMeetingsToMeetingDTOs(List<Meeting> meetings, MeetingConvertCriteriaDTO convertCriteria);

	MeetingDTO getMeetingDTOById(Integer meetingId);







}





