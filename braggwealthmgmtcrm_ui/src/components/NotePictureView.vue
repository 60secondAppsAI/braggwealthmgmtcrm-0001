<template> 


    <div>
        <div class="row card-container">
            <div class="col note-card" v-for="note in notes" :key="note.noteId">
                <div class="note-info">
                
                         <div class="note-image">
                            <img :src="require('@/assets/a01.png')" alt="Note image" class="note-img" />
                        </div>

        		<div class="note-name"><a :href="'#note/' +  note.noteId"  target="_blank" class="note-link">{{ note.clientId }}</a></div>
		  	        		<div class="note-detail">{{ note.content }}</div>
	        		<div class="note-detail">{{ note.createdDate }}</div>
	  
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
        notes: Array,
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

.note-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.note-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.note-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.note-info {
    margin-top: 0px;
}

.note-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.note-details p {
    margin-top: 0px;
    text-align: left;
}

.note-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.note-image {
	height: 200px;

}

.note-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
