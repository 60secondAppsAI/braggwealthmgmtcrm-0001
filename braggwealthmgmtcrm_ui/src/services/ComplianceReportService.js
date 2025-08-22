import http from "../http-common"; 

class ComplianceReportService {
  getAllComplianceReports(searchDTO) {
    console.log(searchDTO)
    return this.getRequest(`/complianceReport/complianceReports`, searchDTO);
  }
 

  get(complianceReportId) {
    return this.getRequest(`/complianceReport/${complianceReportId}`, null);
  }

  findByField(matchData) {
    return this.getRequest(`/complianceReport?field=${matchData}`, null);
  }

  addComplianceReport(data) {
    return http.post("/complianceReport/addComplianceReport", data);
  }

  update(data) {
  	return http.post("/complianceReport/updateComplianceReport", data);
  }
  
  uploadImage(data,complianceReportId) {
  	return http.postForm("/complianceReport/uploadImage/"+complianceReportId, data);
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

export default new ComplianceReportService();
