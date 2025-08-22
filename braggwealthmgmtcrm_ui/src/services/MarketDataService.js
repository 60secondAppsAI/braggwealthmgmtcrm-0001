import http from "../http-common"; 

class MarketDataService {
  getAllMarketDatas(searchDTO) {
    console.log(searchDTO)
    return this.getRequest(`/marketData/marketDatas`, searchDTO);
  }
 

  get(marketDataId) {
    return this.getRequest(`/marketData/${marketDataId}`, null);
  }

  findByField(matchData) {
    return this.getRequest(`/marketData?field=${matchData}`, null);
  }

  addMarketData(data) {
    return http.post("/marketData/addMarketData", data);
  }

  update(data) {
  	return http.post("/marketData/updateMarketData", data);
  }
  
  uploadImage(data,marketDataId) {
  	return http.postForm("/marketData/uploadImage/"+marketDataId, data);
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

export default new MarketDataService();
