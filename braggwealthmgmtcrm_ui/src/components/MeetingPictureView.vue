<template> 


    <div>
        <div class="row card-container">
            <div class="col meeting-card" v-for="meeting in meetings" :key="meeting.meetingId">
                <div class="meeting-info">
                
                         <div class="meeting-image">
                            <img :src="require('@/assets/a01.png')" alt="Meeting image" class="meeting-img" />
                        </div>

        		<div class="meeting-name"><a :href="'#meeting/' +  meeting.meetingId"  target="_blank" class="meeting-link">{{ meeting.clientId }}</a></div>
		  	        		<div class="meeting-detail">{{ meeting.advisorId }}</div>
	        		<div class="meeting-detail">{{ meeting.meetingDate }}</div>
	        		<div class="meeting-detail">{{ meeting.outcome }}</div>
	  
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
        meetings: Array,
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

.meeting-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.meeting-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.meeting-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.meeting-info {
    margin-top: 0px;
}

.meeting-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.meeting-details p {
    margin-top: 0px;
    text-align: left;
}

.meeting-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.meeting-image {
	height: 200px;

}

.meeting-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
