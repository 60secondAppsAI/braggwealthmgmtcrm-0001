<template> 


    <div>
        <div class="row card-container">
            <div class="col complianceReport-card" v-for="complianceReport in complianceReports" :key="complianceReport.complianceReportId">
                <div class="complianceReport-info">
                
                         <div class="complianceReport-image">
                            <img :src="require('@/assets/a01.png')" alt="ComplianceReport image" class="complianceReport-img" />
                        </div>

        		<div class="complianceReport-name"><a :href="'#complianceReport/' +  complianceReport.complianceReportId"  target="_blank" class="complianceReport-link">{{ complianceReport.clientId }}</a></div>
		  	        		<div class="complianceReport-detail">{{ complianceReport.date }}</div>
	        		<div class="complianceReport-detail">{{ complianceReport.status }}</div>
	  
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
        complianceReports: Array,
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

.complianceReport-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.complianceReport-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.complianceReport-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.complianceReport-info {
    margin-top: 0px;
}

.complianceReport-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.complianceReport-details p {
    margin-top: 0px;
    text-align: left;
}

.complianceReport-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.complianceReport-image {
	height: 200px;

}

.complianceReport-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
