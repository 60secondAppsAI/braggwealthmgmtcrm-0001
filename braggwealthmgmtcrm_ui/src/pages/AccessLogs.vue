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
            <accessLog-table
            v-if="accessLogs && accessLogs.length > 0"
				:title="table1.title"
				:sub-title="table1.subTitle"
				:accessLogs="accessLogs"
				:totalElements="totalElements"
				:page="page"
				:columns="table1.columns"
 				@get-all-access-logs="getAllAccessLogs"
             >

            </accessLog-table>
          </div>
        </card>
      </div>

    </div>
  </div>
</template>
<script>
import { Card } from "@/components/Card";

import AccessLogTable from "@/components/AccessLogTable";
import AccessLogService from "../services/AccessLogService";

const tableColumns = [];
const tableData = [
];

export default {
  components: {
    Card,
    AccessLogTable,
  },
  data() {
    return {
      accessLogs: [],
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
    async getAllAccessLogs(sortBy='accessLogId',sortOrder='desc',page="0",size="10") {
      try {
        try {
			const searchDTO = {
				sortBy: sortBy, 
				sortOrder: sortOrder, 
				searchQuery: this.searchQuery,
				page: page, 
				size: size
			};
	        let response = await AccessLogService.getAllAccessLogs(searchDTO);
	        if (!response.data.empty) {
		        if (response.data.accessLogs.length) {
					this.accessLogs = response.data.accessLogs;
				}
      			this.totalElements = response.data.totalElements;
      			this.page = response.data.page;
	        }
        } catch (error) {
          console.error("Error fetching accessLogs:", error);
        }
        
      } catch (error) {
        console.error("Error fetching accessLog details:", error);
      }
    },
  },
  mounted() {
    this.getAllAccessLogs();
  },
  created() {
    this.$root.$on('searchQueryForAccessLogsChanged', (searchQuery) => {
    	this.searchQuery = searchQuery;
    	this.getAllAccessLogs();
    }),
    this.$root.$on('selectedPageSizeChanged', (selectedPageSizeChanged) => {
    	this.pageSize = selectedPageSizeChanged;
    	this.page = 0;
    	this.getAllAccessLogs('accessLogId', 'desc', this.page, this.pageSize);
    })
  }
};
</script>
<style></style>
