<template> 


    <div>
        <div class="row card-container">
            <div class="col auditTrail-card" v-for="auditTrail in auditTrails" :key="auditTrail.auditTrailId">
                <div class="auditTrail-info">
                
                         <div class="auditTrail-image">
                            <img :src="require('@/assets/a01.png')" alt="AuditTrail image" class="auditTrail-img" />
                        </div>

        		<div class="auditTrail-name"><a :href="'#auditTrail/' +  auditTrail.auditTrailId"  target="_blank" class="auditTrail-link">{{ auditTrail.userId }}</a></div>
		  	        		<div class="auditTrail-detail">{{ auditTrail.action }}</div>
	        		<div class="auditTrail-detail">{{ auditTrail.actionDate }}</div>
	  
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
        auditTrails: Array,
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

.auditTrail-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.auditTrail-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.auditTrail-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.auditTrail-info {
    margin-top: 0px;
}

.auditTrail-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.auditTrail-details p {
    margin-top: 0px;
    text-align: left;
}

.auditTrail-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.auditTrail-image {
	height: 200px;

}

.auditTrail-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
