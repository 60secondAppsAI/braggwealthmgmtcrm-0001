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
            <contactLog-table
            v-if="contactLogs && contactLogs.length > 0"
				:title="table1.title"
				:sub-title="table1.subTitle"
				:contactLogs="contactLogs"
				:totalElements="totalElements"
				:page="page"
				:columns="table1.columns"
 				@get-all-contact-logs="getAllContactLogs"
             >

            </contactLog-table>
          </div>
        </card>
      </div>

    </div>
  </div>
</template>
<script>
import { Card } from "@/components/Card";

import ContactLogTable from "@/components/ContactLogTable";
import ContactLogService from "../services/ContactLogService";

const tableColumns = [];
const tableData = [
];

export default {
  components: {
    Card,
    ContactLogTable,
  },
  data() {
    return {
      contactLogs: [],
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
    async getAllContactLogs(sortBy='contactLogId',sortOrder='desc',page="0",size="10") {
      try {
        try {
			const searchDTO = {
				sortBy: sortBy, 
				sortOrder: sortOrder, 
				searchQuery: this.searchQuery,
				page: page, 
				size: size
			};
	        let response = await ContactLogService.getAllContactLogs(searchDTO);
	        if (!response.data.empty) {
		        if (response.data.contactLogs.length) {
					this.contactLogs = response.data.contactLogs;
				}
      			this.totalElements = response.data.totalElements;
      			this.page = response.data.page;
	        }
        } catch (error) {
          console.error("Error fetching contactLogs:", error);
        }
        
      } catch (error) {
        console.error("Error fetching contactLog details:", error);
      }
    },
  },
  mounted() {
    this.getAllContactLogs();
  },
  created() {
    this.$root.$on('searchQueryForContactLogsChanged', (searchQuery) => {
    	this.searchQuery = searchQuery;
    	this.getAllContactLogs();
    }),
    this.$root.$on('selectedPageSizeChanged', (selectedPageSizeChanged) => {
    	this.pageSize = selectedPageSizeChanged;
    	this.page = 0;
    	this.getAllContactLogs('contactLogId', 'desc', this.page, this.pageSize);
    })
  }
};
</script>
<style></style>
