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
            <investment-table
            v-if="investments && investments.length > 0"
				:title="table1.title"
				:sub-title="table1.subTitle"
				:investments="investments"
				:totalElements="totalElements"
				:page="page"
				:columns="table1.columns"
 				@get-all-investments="getAllInvestments"
             >

            </investment-table>
          </div>
        </card>
      </div>

    </div>
  </div>
</template>
<script>
import { Card } from "@/components/Card";

import InvestmentTable from "@/components/InvestmentTable";
import InvestmentService from "../services/InvestmentService";

const tableColumns = [];
const tableData = [
];

export default {
  components: {
    Card,
    InvestmentTable,
  },
  data() {
    return {
      investments: [],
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
    async getAllInvestments(sortBy='investmentId',sortOrder='desc',page="0",size="10") {
      try {
        try {
			const searchDTO = {
				sortBy: sortBy, 
				sortOrder: sortOrder, 
				searchQuery: this.searchQuery,
				page: page, 
				size: size
			};
	        let response = await InvestmentService.getAllInvestments(searchDTO);
	        if (!response.data.empty) {
		        if (response.data.investments.length) {
					this.investments = response.data.investments;
				}
      			this.totalElements = response.data.totalElements;
      			this.page = response.data.page;
	        }
        } catch (error) {
          console.error("Error fetching investments:", error);
        }
        
      } catch (error) {
        console.error("Error fetching investment details:", error);
      }
    },
  },
  mounted() {
    this.getAllInvestments();
  },
  created() {
    this.$root.$on('searchQueryForInvestmentsChanged', (searchQuery) => {
    	this.searchQuery = searchQuery;
    	this.getAllInvestments();
    }),
    this.$root.$on('selectedPageSizeChanged', (selectedPageSizeChanged) => {
    	this.pageSize = selectedPageSizeChanged;
    	this.page = 0;
    	this.getAllInvestments('investmentId', 'desc', this.page, this.pageSize);
    })
  }
};
</script>
<style></style>
