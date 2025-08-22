package com.braggwealthmgmtcrm.service.impl;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;
import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;



import com.braggwealthmgmtcrm.dao.GenericDAO;
import com.braggwealthmgmtcrm.service.GenericService;
import com.braggwealthmgmtcrm.service.impl.GenericServiceImpl;
import com.braggwealthmgmtcrm.dao.GoalDAO;
import com.braggwealthmgmtcrm.domain.Goal;
import com.braggwealthmgmtcrm.dto.GoalDTO;
import com.braggwealthmgmtcrm.dto.GoalSearchDTO;
import com.braggwealthmgmtcrm.dto.GoalPageDTO;
import com.braggwealthmgmtcrm.dto.GoalConvertCriteriaDTO;
import com.braggwealthmgmtcrm.dto.common.RequestDTO;
import com.braggwealthmgmtcrm.dto.common.ResultDTO;
import com.braggwealthmgmtcrm.service.GoalService;
import com.braggwealthmgmtcrm.util.ControllerUtils;





@Service
public class GoalServiceImpl extends GenericServiceImpl<Goal, Integer> implements GoalService {

    private final static Logger logger = LoggerFactory.getLogger(GoalServiceImpl.class);

	@Autowired
	GoalDAO goalDao;

	


	@Override
	public GenericDAO<Goal, Integer> getDAO() {
		return (GenericDAO<Goal, Integer>) goalDao;
	}
	
	public List<Goal> findAll () {
		List<Goal> goals = goalDao.findAll();
		
		return goals;	
		
	}

	public ResultDTO addGoal(GoalDTO goalDTO, RequestDTO requestDTO) {

		Goal goal = new Goal();

		goal.setGoalId(goalDTO.getGoalId());


		goal.setClientId(goalDTO.getClientId());


		goal.setDescription(goalDTO.getDescription());


		goal.setTargetDate(goalDTO.getTargetDate());


		goal.setProgress(goalDTO.getProgress());


		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());

		goal = goalDao.save(goal);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<Goal> getAllGoals(Pageable pageable) {
		return goalDao.findAll(pageable);
	}

	public Page<Goal> getAllGoals(Specification<Goal> spec, Pageable pageable) {
		return goalDao.findAll(spec, pageable);
	}

	public ResponseEntity<GoalPageDTO> getGoals(GoalSearchDTO goalSearchDTO) {
	
			Integer goalId = goalSearchDTO.getGoalId(); 
 			Integer clientId = goalSearchDTO.getClientId(); 
 			String description = goalSearchDTO.getDescription(); 
    			String sortBy = goalSearchDTO.getSortBy();
			String sortOrder = goalSearchDTO.getSortOrder();
			String searchQuery = goalSearchDTO.getSearchQuery();
			Integer page = goalSearchDTO.getPage();
			Integer size = goalSearchDTO.getSize();

	        Specification<Goal> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, goalId, "goalId"); 
			
			spec = ControllerUtils.andIfNecessary(spec, clientId, "clientId"); 
			
			spec = ControllerUtils.andIfNecessary(spec, description, "description"); 
			
 			
			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

             cb.like(cb.lower(root.get("description")), "%" + searchQuery.toLowerCase() + "%") 
		));}
		
		Sort sort = Sort.unsorted();
		if (sortBy != null && !sortBy.isEmpty() && sortOrder != null && !sortOrder.isEmpty()) {
			if (sortOrder.equalsIgnoreCase("asc")) {
				sort = Sort.by(sortBy).ascending();
			} else if (sortOrder.equalsIgnoreCase("desc")) {
				sort = Sort.by(sortBy).descending();
			}
		}
		Pageable pageable = PageRequest.of(page, size, sort);

		Page<Goal> goals = this.getAllGoals(spec, pageable);
		
		//System.out.println(String.valueOf(goals.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(goals.getTotalPages()));
		
		List<Goal> goalsList = goals.getContent();
		
		GoalConvertCriteriaDTO convertCriteria = new GoalConvertCriteriaDTO();
		List<GoalDTO> goalDTOs = this.convertGoalsToGoalDTOs(goalsList,convertCriteria);
		
		GoalPageDTO goalPageDTO = new GoalPageDTO();
		goalPageDTO.setGoals(goalDTOs);
		goalPageDTO.setTotalElements(goals.getTotalElements());
		return ResponseEntity.ok(goalPageDTO);
	}

	public List<GoalDTO> convertGoalsToGoalDTOs(List<Goal> goals, GoalConvertCriteriaDTO convertCriteria) {
		
		List<GoalDTO> goalDTOs = new ArrayList<GoalDTO>();
		
		for (Goal goal : goals) {
			goalDTOs.add(convertGoalToGoalDTO(goal,convertCriteria));
		}
		
		return goalDTOs;

	}
	
	public GoalDTO convertGoalToGoalDTO(Goal goal, GoalConvertCriteriaDTO convertCriteria) {
		
		GoalDTO goalDTO = new GoalDTO();
		
		goalDTO.setGoalId(goal.getGoalId());

	
		goalDTO.setClientId(goal.getClientId());

	
		goalDTO.setDescription(goal.getDescription());

	
		goalDTO.setTargetDate(goal.getTargetDate());

	
		goalDTO.setProgress(goal.getProgress());

	

		
		return goalDTO;
	}

	public ResultDTO updateGoal(GoalDTO goalDTO, RequestDTO requestDTO) {
		
		Goal goal = goalDao.getById(goalDTO.getGoalId());

		goal.setGoalId(ControllerUtils.setValue(goal.getGoalId(), goalDTO.getGoalId()));

		goal.setClientId(ControllerUtils.setValue(goal.getClientId(), goalDTO.getClientId()));

		goal.setDescription(ControllerUtils.setValue(goal.getDescription(), goalDTO.getDescription()));

		goal.setTargetDate(ControllerUtils.setValue(goal.getTargetDate(), goalDTO.getTargetDate()));

		goal.setProgress(ControllerUtils.setValue(goal.getProgress(), goalDTO.getProgress()));



        goal = goalDao.save(goal);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public GoalDTO getGoalDTOById(Integer goalId) {
	
		Goal goal = goalDao.getById(goalId);
			
		
		GoalConvertCriteriaDTO convertCriteria = new GoalConvertCriteriaDTO();
		return(this.convertGoalToGoalDTO(goal,convertCriteria));
	}







}
