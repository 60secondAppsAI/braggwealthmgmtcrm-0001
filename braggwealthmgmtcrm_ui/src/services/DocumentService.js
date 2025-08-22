import http from "../http-common"; 

class DocumentService {
  getAllDocuments(searchDTO) {
    console.log(searchDTO)
    return this.getRequest(`/document/documents`, searchDTO);
  }
 

  get(documentId) {
    return this.getRequest(`/document/${documentId}`, null);
  }

  findByField(matchData) {
    return this.getRequest(`/document?field=${matchData}`, null);
  }

  addDocument(data) {
    return http.post("/document/addDocument", data);
  }

  update(data) {
  	return http.post("/document/updateDocument", data);
  }
  
  uploadImage(data,documentId) {
  	return http.postForm("/document/uploadImage/"+documentId, data);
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

export default new DocumentService();
