import http from "../http-common"; 

class InvestmentService {
  getAllInvestments(searchDTO) {
    console.log(searchDTO)
    return this.getRequest(`/investment/investments`, searchDTO);
  }
 

  get(investmentId) {
    return this.getRequest(`/investment/${investmentId}`, null);
  }

  findByField(matchData) {
    return this.getRequest(`/investment?field=${matchData}`, null);
  }

  addInvestment(data) {
    return http.post("/investment/addInvestment", data);
  }

  update(data) {
  	return http.post("/investment/updateInvestment", data);
  }
  
  uploadImage(data,investmentId) {
  	return http.postForm("/investment/uploadImage/"+investmentId, data);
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

export default new InvestmentService();
