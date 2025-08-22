<template> 


    <div>
        <div class="row card-container">
            <div class="col fee-card" v-for="fee in fees" :key="fee.feeId">
                <div class="fee-info">
                
                         <div class="fee-image">
                            <img :src="require('@/assets/a01.png')" alt="Fee image" class="fee-img" />
                        </div>

        		<div class="fee-name"><a :href="'#fee/' +  fee.feeId"  target="_blank" class="fee-link">{{ fee.portfolioId }}</a></div>
		  	        		<div class="fee-detail">{{ fee.amount }}</div>
	        		<div class="fee-detail">{{ fee.chargedDate }}</div>
	  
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
        fees: Array,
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

.fee-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.fee-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.fee-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.fee-info {
    margin-top: 0px;
}

.fee-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.fee-details p {
    margin-top: 0px;
    text-align: left;
}

.fee-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.fee-image {
	height: 200px;

}

.fee-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
