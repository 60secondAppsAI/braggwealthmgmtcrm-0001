<template> 


    <div>
        <div class="row card-container">
            <div class="col client-card" v-for="client in clients" :key="client.clientId">
                <div class="client-info">
                
                         <div class="client-image">
                            <img :src="require('@/assets/a01.png')" alt="Client image" class="client-img" />
                        </div>

        		<div class="client-name"><a :href="'#client/' +  client.clientId"  target="_blank" class="client-link">{{ client.firstName }}</a></div>
		  	        		<div class="client-detail">{{ client.lastName }}</div>
	        		<div class="client-detail">{{ client.email }}</div>
	        		<div class="client-detail">{{ client.phone }}</div>
	        		<div class="client-detail">{{ client.address }}</div>
	  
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
        clients: Array,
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

.client-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.client-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.client-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.client-info {
    margin-top: 0px;
}

.client-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.client-details p {
    margin-top: 0px;
    text-align: left;
}

.client-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.client-image {
	height: 200px;

}

.client-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
