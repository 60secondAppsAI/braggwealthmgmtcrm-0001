package com.braggwealthmgmtcrm.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.braggwealthmgmtcrm.domain.Note;
import com.braggwealthmgmtcrm.dto.NoteDTO;
import com.braggwealthmgmtcrm.dto.NoteSearchDTO;
import com.braggwealthmgmtcrm.dto.NotePageDTO;
import com.braggwealthmgmtcrm.dto.NoteConvertCriteriaDTO;
import com.braggwealthmgmtcrm.service.GenericService;
import com.braggwealthmgmtcrm.dto.common.RequestDTO;
import com.braggwealthmgmtcrm.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface NoteService extends GenericService<Note, Integer> {

	List<Note> findAll();

	ResultDTO addNote(NoteDTO noteDTO, RequestDTO requestDTO);

	ResultDTO updateNote(NoteDTO noteDTO, RequestDTO requestDTO);

    Page<Note> getAllNotes(Pageable pageable);

    Page<Note> getAllNotes(Specification<Note> spec, Pageable pageable);

	ResponseEntity<NotePageDTO> getNotes(NoteSearchDTO noteSearchDTO);
	
	List<NoteDTO> convertNotesToNoteDTOs(List<Note> notes, NoteConvertCriteriaDTO convertCriteria);

	NoteDTO getNoteDTOById(Integer noteId);







}





