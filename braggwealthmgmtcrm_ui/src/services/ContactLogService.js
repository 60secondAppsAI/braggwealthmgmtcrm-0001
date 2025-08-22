import http from "../http-common"; 

class ContactLogService {
  getAllContactLogs(searchDTO) {
    console.log(searchDTO)
    return this.getRequest(`/contactLog/contactLogs`, searchDTO);
  }
 

  get(contactLogId) {
    return this.getRequest(`/contactLog/${contactLogId}`, null);
  }

  findByField(matchData) {
    return this.getRequest(`/contactLog?field=${matchData}`, null);
  }

  addContactLog(data) {
    return http.post("/contactLog/addContactLog", data);
  }

  update(data) {
  	return http.post("/contactLog/updateContactLog", data);
  }
  
  uploadImage(data,contactLogId) {
  	return http.postForm("/contactLog/uploadImage/"+contactLogId, data);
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

export default new ContactLogService();
