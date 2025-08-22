import http from "../http-common"; 

class MeetingService {
  getAllMeetings(searchDTO) {
    console.log(searchDTO)
    return this.getRequest(`/meeting/meetings`, searchDTO);
  }
 

  get(meetingId) {
    return this.getRequest(`/meeting/${meetingId}`, null);
  }

  findByField(matchData) {
    return this.getRequest(`/meeting?field=${matchData}`, null);
  }

  addMeeting(data) {
    return http.post("/meeting/addMeeting", data);
  }

  update(data) {
  	return http.post("/meeting/updateMeeting", data);
  }
  
  uploadImage(data,meetingId) {
  	return http.postForm("/meeting/uploadImage/"+meetingId, data);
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

export default new MeetingService();
