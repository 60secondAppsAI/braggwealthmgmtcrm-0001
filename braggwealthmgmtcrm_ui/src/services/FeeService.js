import http from "../http-common"; 

class FeeService {
  getAllFees(searchDTO) {
    console.log(searchDTO)
    return this.getRequest(`/fee/fees`, searchDTO);
  }
 

  get(feeId) {
    return this.getRequest(`/fee/${feeId}`, null);
  }

  findByField(matchData) {
    return this.getRequest(`/fee?field=${matchData}`, null);
  }

  addFee(data) {
    return http.post("/fee/addFee", data);
  }

  update(data) {
  	return http.post("/fee/updateFee", data);
  }
  
  uploadImage(data,feeId) {
  	return http.postForm("/fee/uploadImage/"+feeId, data);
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

export default new FeeService();
