<template> 


    <div>
        <div class="row card-container">
            <div class="col advisor-card" v-for="advisor in advisors" :key="advisor.advisorId">
                <div class="advisor-info">
                
                         <div class="advisor-image">
                            <img :src="require('@/assets/a01.png')" alt="Advisor image" class="advisor-img" />
                        </div>

        		<div class="advisor-name"><a :href="'#advisor/' +  advisor.advisorId"  target="_blank" class="advisor-link">{{ advisor.firstName }}</a></div>
		  	        		<div class="advisor-detail">{{ advisor.lastName }}</div>
	        		<div class="advisor-detail">{{ advisor.email }}</div>
	        		<div class="advisor-detail">{{ advisor.phone }}</div>
	        		<div class="advisor-detail">{{ advisor.specialty }}</div>
	  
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
        advisors: Array,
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

.advisor-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.advisor-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.advisor-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.advisor-info {
    margin-top: 0px;
}

.advisor-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.advisor-details p {
    margin-top: 0px;
    text-align: left;
}

.advisor-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.advisor-image {
	height: 200px;

}

.advisor-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
