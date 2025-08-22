import http from "../http-common"; 

class GoalService {
  getAllGoals(searchDTO) {
    console.log(searchDTO)
    return this.getRequest(`/goal/goals`, searchDTO);
  }
 

  get(goalId) {
    return this.getRequest(`/goal/${goalId}`, null);
  }

  findByField(matchData) {
    return this.getRequest(`/goal?field=${matchData}`, null);
  }

  addGoal(data) {
    return http.post("/goal/addGoal", data);
  }

  update(data) {
  	return http.post("/goal/updateGoal", data);
  }
  
  uploadImage(data,goalId) {
  	return http.postForm("/goal/uploadImage/"+goalId, data);
  }




	postRequest(url, data) {
		return http.post(url, data);
      };

	getRequest(url, params) {
        return http.get(url, {
        	params: params
        });
    };

}

export default new GoalService();
