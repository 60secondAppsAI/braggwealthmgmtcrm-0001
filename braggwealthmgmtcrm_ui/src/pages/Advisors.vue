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
            <advisor-table
            v-if="advisors && advisors.length > 0"
				:title="table1.title"
				:sub-title="table1.subTitle"
				:advisors="advisors"
				:totalElements="totalElements"
				:page="page"
				:columns="table1.columns"
 				@get-all-advisors="getAllAdvisors"
             >

            </advisor-table>
          </div>
        </card>
      </div>

    </div>
  </div>
</template>
<script>
import { Card } from "@/components/Card";

import AdvisorTable from "@/components/AdvisorTable";
import AdvisorService from "../services/AdvisorService";

const tableColumns = [];
const tableData = [
];

export default {
  components: {
    Card,
    AdvisorTable,
  },
  data() {
    return {
      advisors: [],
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
    async getAllAdvisors(sortBy='advisorId',sortOrder='desc',page="0",size="10") {
      try {
        try {
			const searchDTO = {
				sortBy: sortBy, 
				sortOrder: sortOrder, 
				searchQuery: this.searchQuery,
				page: page, 
				size: size
			};
	        let response = await AdvisorService.getAllAdvisors(searchDTO);
	        if (!response.data.empty) {
		        if (response.data.advisors.length) {
					this.advisors = response.data.advisors;
				}
      			this.totalElements = response.data.totalElements;
      			this.page = response.data.page;
	        }
        } catch (error) {
          console.error("Error fetching advisors:", error);
        }
        
      } catch (error) {
        console.error("Error fetching advisor details:", error);
      }
    },
  },
  mounted() {
    this.getAllAdvisors();
  },
  created() {
    this.$root.$on('searchQueryForAdvisorsChanged', (searchQuery) => {
    	this.searchQuery = searchQuery;
    	this.getAllAdvisors();
    }),
    this.$root.$on('selectedPageSizeChanged', (selectedPageSizeChanged) => {
    	this.pageSize = selectedPageSizeChanged;
    	this.page = 0;
    	this.getAllAdvisors('advisorId', 'desc', this.page, this.pageSize);
    })
  }
};
</script>
<style></style>
