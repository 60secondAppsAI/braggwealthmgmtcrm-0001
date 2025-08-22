<template> 


    <div>
        <div class="row card-container">
            <div class="col document-card" v-for="document in documents" :key="document.documentId">
                <div class="document-info">
                
                         <div class="document-image">
                            <img :src="require('@/assets/a01.png')" alt="Document image" class="document-img" />
                        </div>

        		<div class="document-name"><a :href="'#document/' +  document.documentId"  target="_blank" class="document-link">{{ document.clientId }}</a></div>
		  	        		<div class="document-detail">{{ document.title }}</div>
	        		<div class="document-detail">{{ document.uploadDate }}</div>
	  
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
        documents: Array,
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

.document-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.document-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.document-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.document-info {
    margin-top: 0px;
}

.document-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.document-details p {
    margin-top: 0px;
    text-align: left;
}

.document-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.document-image {
	height: 200px;

}

.document-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
