<template> 


    <div>
        <div class="row card-container">
            <div class="col accessLog-card" v-for="accessLog in accessLogs" :key="accessLog.accessLogId">
                <div class="accessLog-info">
                
                         <div class="accessLog-image">
                            <img :src="require('@/assets/a01.png')" alt="AccessLog image" class="accessLog-img" />
                        </div>

        		<div class="accessLog-name"><a :href="'#accessLog/' +  accessLog.accessLogId"  target="_blank" class="accessLog-link">{{ accessLog.userId }}</a></div>
		  	        		<div class="accessLog-detail">{{ accessLog.accessDate }}</div>
	        		<div class="accessLog-detail">{{ accessLog.activity }}</div>
	  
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
        accessLogs: Array,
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

.accessLog-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.accessLog-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.accessLog-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.accessLog-info {
    margin-top: 0px;
}

.accessLog-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.accessLog-details p {
    margin-top: 0px;
    text-align: left;
}

.accessLog-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.accessLog-image {
	height: 200px;

}

.accessLog-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
