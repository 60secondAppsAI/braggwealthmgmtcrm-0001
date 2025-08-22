<template> 


    <div>
        <div class="row card-container">
            <div class="col contactLog-card" v-for="contactLog in contactLogs" :key="contactLog.contactLogId">
                <div class="contactLog-info">
                
                         <div class="contactLog-image">
                            <img :src="require('@/assets/a01.png')" alt="ContactLog image" class="contactLog-img" />
                        </div>

        		<div class="contactLog-name"><a :href="'#contactLog/' +  contactLog.contactLogId"  target="_blank" class="contactLog-link">{{ contactLog.clientId }}</a></div>
		  	        		<div class="contactLog-detail">{{ contactLog.advisorId }}</div>
	        		<div class="contactLog-detail">{{ contactLog.contactDate }}</div>
	        		<div class="contactLog-detail">{{ contactLog.notes }}</div>
	  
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
        contactLogs: Array,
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

.contactLog-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.contactLog-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.contactLog-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.contactLog-info {
    margin-top: 0px;
}

.contactLog-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.contactLog-details p {
    margin-top: 0px;
    text-align: left;
}

.contactLog-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.contactLog-image {
	height: 200px;

}

.contactLog-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
