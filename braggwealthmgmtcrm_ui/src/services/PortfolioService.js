import http from "../http-common"; 

class PortfolioService {
  getAllPortfolios(searchDTO) {
    console.log(searchDTO)
    return this.getRequest(`/portfolio/portfolios`, searchDTO);
  }
 

  get(portfolioId) {
    return this.getRequest(`/portfolio/${portfolioId}`, null);
  }

  findByField(matchData) {
    return this.getRequest(`/portfolio?field=${matchData}`, null);
  }

  addPortfolio(data) {
    return http.post("/portfolio/addPortfolio", data);
  }

  update(data) {
  	return http.post("/portfolio/updatePortfolio", data);
  }
  
  uploadImage(data,portfolioId) {
  	return http.postForm("/portfolio/uploadImage/"+portfolioId, data);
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

export default new PortfolioService();
