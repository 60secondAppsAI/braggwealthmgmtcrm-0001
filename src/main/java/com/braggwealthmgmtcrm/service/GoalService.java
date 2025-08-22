package com.braggwealthmgmtcrm.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.braggwealthmgmtcrm.domain.Goal;
import com.braggwealthmgmtcrm.dto.GoalDTO;
import com.braggwealthmgmtcrm.dto.GoalSearchDTO;
import com.braggwealthmgmtcrm.dto.GoalPageDTO;
import com.braggwealthmgmtcrm.dto.GoalConvertCriteriaDTO;
import com.braggwealthmgmtcrm.service.GenericService;
import com.braggwealthmgmtcrm.dto.common.RequestDTO;
import com.braggwealthmgmtcrm.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface GoalService extends GenericService<Goal, Integer> {

	List<Goal> findAll();

	ResultDTO addGoal(GoalDTO goalDTO, RequestDTO requestDTO);

	ResultDTO updateGoal(GoalDTO goalDTO, RequestDTO requestDTO);

    Page<Goal> getAllGoals(Pageable pageable);

    Page<Goal> getAllGoals(Specification<Goal> spec, Pageable pageable);

	ResponseEntity<GoalPageDTO> getGoals(GoalSearchDTO goalSearchDTO);
	
	List<GoalDTO> convertGoalsToGoalDTOs(List<Goal> goals, GoalConvertCriteriaDTO convertCriteria);

	GoalDTO getGoalDTOById(Integer goalId);







}





