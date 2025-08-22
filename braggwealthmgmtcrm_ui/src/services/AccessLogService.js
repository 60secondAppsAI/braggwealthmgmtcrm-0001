import http from "../http-common"; 

class AccessLogService {
  getAllAccessLogs(searchDTO) {
    console.log(searchDTO)
    return this.getRequest(`/accessLog/accessLogs`, searchDTO);
  }
 

  get(accessLogId) {
    return this.getRequest(`/accessLog/${accessLogId}`, null);
  }

  findByField(matchData) {
    return this.getRequest(`/accessLog?field=${matchData}`, null);
  }

  addAccessLog(data) {
    return http.post("/accessLog/addAccessLog", data);
  }

  update(data) {
  	return http.post("/accessLog/updateAccessLog", data);
  }
  
  uploadImage(data,accessLogId) {
  	return http.postForm("/accessLog/uploadImage/"+accessLogId, data);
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

export default new AccessLogService();
