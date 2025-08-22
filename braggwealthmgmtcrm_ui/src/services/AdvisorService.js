import http from "../http-common"; 

class AdvisorService {
  getAllAdvisors(searchDTO) {
    console.log(searchDTO)
    return this.getRequest(`/advisor/advisors`, searchDTO);
  }
 

  get(advisorId) {
    return this.getRequest(`/advisor/${advisorId}`, null);
  }

  findByField(matchData) {
    return this.getRequest(`/advisor?field=${matchData}`, null);
  }

  addAdvisor(data) {
    return http.post("/advisor/addAdvisor", data);
  }

  update(data) {
  	return http.post("/advisor/updateAdvisor", data);
  }
  
  uploadImage(data,advisorId) {
  	return http.postForm("/advisor/uploadImage/"+advisorId, data);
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

export default new AdvisorService();
