<template> 


    <div>
        <div class="row card-container">
            <div class="col marketData-card" v-for="marketData in marketDatas" :key="marketData.marketDataId">
                <div class="marketData-info">
                
                         <div class="marketData-image">
                            <img :src="require('@/assets/a01.png')" alt="MarketData image" class="marketData-img" />
                        </div>

        		<div class="marketData-name"><a :href="'#marketData/' +  marketData.marketDataId"  target="_blank" class="marketData-link">{{ marketData.date }}</a></div>
		  	        		<div class="marketData-detail">{{ marketData.dataPoint }}</div>
	        		<div class="marketData-detail">{{ marketData.value }}</div>
	  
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
        marketDatas: Array,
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

.marketData-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.marketData-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.marketData-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.marketData-info {
    margin-top: 0px;
}

.marketData-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.marketData-details p {
    margin-top: 0px;
    text-align: left;
}

.marketData-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.marketData-image {
	height: 200px;

}

.marketData-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
