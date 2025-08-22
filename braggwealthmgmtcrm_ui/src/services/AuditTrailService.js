import http from "../http-common"; 

class AuditTrailService {
  getAllAuditTrails(searchDTO) {
    console.log(searchDTO)
    return this.getRequest(`/auditTrail/auditTrails`, searchDTO);
  }
 

  get(auditTrailId) {
    return this.getRequest(`/auditTrail/${auditTrailId}`, null);
  }

  findByField(matchData) {
    return this.getRequest(`/auditTrail?field=${matchData}`, null);
  }

  addAuditTrail(data) {
    return http.post("/auditTrail/addAuditTrail", data);
  }

  update(data) {
  	return http.post("/auditTrail/updateAuditTrail", data);
  }
  
  uploadImage(data,auditTrailId) {
  	return http.postForm("/auditTrail/uploadImage/"+auditTrailId, data);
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

export default new AuditTrailService();
