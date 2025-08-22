package com.braggwealthmgmtcrm.dao;

import java.util.List;

import com.braggwealthmgmtcrm.dao.GenericDAO;
import com.braggwealthmgmtcrm.domain.Note;





public interface NoteDAO extends GenericDAO<Note, Integer> {
  
	List<Note> findAll();
	






}


