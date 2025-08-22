<template> 


    <div>
        <div class="row card-container">
            <div class="col task-card" v-for="task in tasks" :key="task.taskId">
                <div class="task-info">
                
                         <div class="task-image">
                            <img :src="require('@/assets/a01.png')" alt="Task image" class="task-img" />
                        </div>

        		<div class="task-name"><a :href="'#task/' +  task.taskId"  target="_blank" class="task-link">{{ task.advisorId }}</a></div>
		  	        		<div class="task-detail">{{ task.description }}</div>
	        		<div class="task-detail">{{ task.dueDate }}</div>
	  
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
        tasks: Array,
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

.task-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.task-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.task-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.task-info {
    margin-top: 0px;
}

.task-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.task-details p {
    margin-top: 0px;
    text-align: left;
}

.task-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.task-image {
	height: 200px;

}

.task-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
