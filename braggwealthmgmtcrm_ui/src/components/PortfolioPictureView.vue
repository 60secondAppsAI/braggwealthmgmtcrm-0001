<template> 


    <div>
        <div class="row card-container">
            <div class="col portfolio-card" v-for="portfolio in portfolios" :key="portfolio.portfolioId">
                <div class="portfolio-info">
                
                         <div class="portfolio-image">
                            <img :src="require('@/assets/a01.png')" alt="Portfolio image" class="portfolio-img" />
                        </div>

        		<div class="portfolio-name"><a :href="'#portfolio/' +  portfolio.portfolioId"  target="_blank" class="portfolio-link">{{ portfolio.clientId }}</a></div>
		  	        		<div class="portfolio-detail">{{ portfolio.advisorId }}</div>
	        		<div class="portfolio-detail">{{ portfolio.totalValue }}</div>
	        		<div class="portfolio-detail">{{ portfolio.riskLevel }}</div>
	  
                </div>
            </div>
        </div>
    </div>
</template>
  
<script>

export default {
    components: {
    },
    props: {
        portfolios: Array,
    },

    methods: {

    },
};
</script>
  
<style scoped>
.card-container {
    display: flex;
    column-gap: 15px;
    flex-wrap: wrap;
    margin: 5px;

}

.card {
    max-width: 230px;

}

.portfolio-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.portfolio-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.portfolio-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.portfolio-info {
    margin-top: 0px;
}

.portfolio-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.portfolio-details p {
    margin-top: 0px;
    text-align: left;
}

.portfolio-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.portfolio-image {
	height: 200px;

}

.portfolio-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
