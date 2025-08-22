<template>
  <div class="content">
    <div class="row">
      <div class="col-12">
        <card class="card-plain">
          <!-- <template slot="header">
            <h4 class="card-title">Table on Plain Background</h4>
            <p class="category">Here is a subtitle for this table</p>
          </template>-->
          <div class="table-full-width text-left">
            <document-table
            v-if="documents && documents.length > 0"
				:title="table1.title"
				:sub-title="table1.subTitle"
				:documents="documents"
				:totalElements="totalElements"
				:page="page"
				:columns="table1.columns"
 				@get-all-documents="getAllDocuments"
             >

            </document-table>
          </div>
        </card>
      </div>

    </div>
  </div>
</template>
<script>
import { Card } from "@/components/Card";

import DocumentTable from "@/components/DocumentTable";
import DocumentService from "../services/DocumentService";

const tableColumns = [];
const tableData = [
];

export default {
  components: {
    Card,
    DocumentTable,
  },
  data() {
    return {
      documents: [],
	  totalElements: 0,
      page: 0,
      searchQuery: '',     
      table1: {
        title: "Simple Table",
        columns: [...tableColumns],
        data: [...tableData],
      },
    };
  },
  methods: {
    async getAllDocuments(sortBy='documentId',sortOrder='desc',page="0",size="10") {
      try {
        try {
			const searchDTO = {
				sortBy: sortBy, 
				sortOrder: sortOrder, 
				searchQuery: this.searchQuery,
				page: page, 
				size: size
			};
	        let response = await DocumentService.getAllDocuments(searchDTO);
	        if (!response.data.empty) {
		        if (response.data.documents.length) {
					this.documents = response.data.documents;
				}
      			this.totalElements = response.data.totalElements;
      			this.page = response.data.page;
	        }
        } catch (error) {
          console.error("Error fetching documents:", error);
        }
        
      } catch (error) {
        console.error("Error fetching document details:", error);
      }
    },
  },
  mounted() {
    this.getAllDocuments();
  },
  created() {
    this.$root.$on('searchQueryForDocumentsChanged', (searchQuery) => {
    	this.searchQuery = searchQuery;
    	this.getAllDocuments();
    }),
    this.$root.$on('selectedPageSizeChanged', (selectedPageSizeChanged) => {
    	this.pageSize = selectedPageSizeChanged;
    	this.page = 0;
    	this.getAllDocuments('documentId', 'desc', this.page, this.pageSize);
    })
  }
};
</script>
<style></style>
