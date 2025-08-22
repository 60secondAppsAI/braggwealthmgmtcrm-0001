<template> 


    <div>
        <div class="row card-container">
            <div class="col goal-card" v-for="goal in goals" :key="goal.goalId">
                <div class="goal-info">
                
                         <div class="goal-image">
                            <img :src="require('@/assets/a01.png')" alt="Goal image" class="goal-img" />
                        </div>

        		<div class="goal-name"><a :href="'#goal/' +  goal.goalId"  target="_blank" class="goal-link">{{ goal.clientId }}</a></div>
		  	        		<div class="goal-detail">{{ goal.description }}</div>
	        		<div class="goal-detail">{{ goal.targetDate }}</div>
	        		<div class="goal-detail">{{ goal.progress }}</div>
	  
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
        goals: Array,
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

.goal-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.goal-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.goal-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.goal-info {
    margin-top: 0px;
}

.goal-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.goal-details p {
    margin-top: 0px;
    text-align: left;
}

.goal-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.goal-image {
	height: 200px;

}

.goal-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
