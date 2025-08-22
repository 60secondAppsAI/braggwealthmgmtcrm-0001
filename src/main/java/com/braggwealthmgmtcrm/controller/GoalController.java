package com.braggwealthmgmtcrm.controller;

import java.io.IOException;
import java.text.MessageFormat;
import java.util.List;
import java.util.ArrayList;


import com.braggwealthmgmtcrm.util.Util;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.sql.Timestamp;
import java.util.Date;

import com.braggwealthmgmtcrm.domain.Goal;
import com.braggwealthmgmtcrm.dto.GoalDTO;
import com.braggwealthmgmtcrm.dto.GoalSearchDTO;
import com.braggwealthmgmtcrm.dto.GoalPageDTO;
import com.braggwealthmgmtcrm.service.GoalService;
import com.braggwealthmgmtcrm.dto.common.RequestDTO;
import com.braggwealthmgmtcrm.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/goal")
@RestController
public class GoalController {

	private final static Logger logger = LoggerFactory.getLogger(GoalController.class);

	@Autowired
	GoalService goalService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<Goal> getAll() {

		List<Goal> goals = goalService.findAll();
		
		return goals;	
	}

	@GetMapping(value = "/{goalId}")
	@ResponseBody
	public GoalDTO getGoal(@PathVariable Integer goalId) {
		
		return (goalService.getGoalDTOById(goalId));
	}

 	@RequestMapping(value = "/addGoal", method = RequestMethod.POST)
	public ResponseEntity<?> addGoal(@RequestBody GoalDTO goalDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = goalService.addGoal(goalDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/goals")
	public ResponseEntity<GoalPageDTO> getGoals(GoalSearchDTO goalSearchDTO) {
 
		return goalService.getGoals(goalSearchDTO);
	}	

	@RequestMapping(value = "/updateGoal", method = RequestMethod.POST)
	public ResponseEntity<?> updateGoal(@RequestBody GoalDTO goalDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = goalService.updateGoal(goalDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}



}
