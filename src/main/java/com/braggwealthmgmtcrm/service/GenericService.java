package com.braggwealthmgmtcrm.service;

import com.braggwealthmgmtcrm.dao.GenericDAO;

public interface GenericService<T, ID> {

    abstract GenericDAO<T, ID> getDAO();

    T getById(Integer id) ;

}