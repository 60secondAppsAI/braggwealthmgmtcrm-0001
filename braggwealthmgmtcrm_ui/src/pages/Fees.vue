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
            <fee-table
            v-if="fees && fees.length > 0"
				:title="table1.title"
				:sub-title="table1.subTitle"
				:fees="fees"
				:totalElements="totalElements"
				:page="page"
				:columns="table1.columns"
 				@get-all-fees="getAllFees"
             >

            </fee-table>
          </div>
        </card>
      </div>

    </div>
  </div>
</template>
<script>
import { Card } from "@/components/Card";

import FeeTable from "@/components/FeeTable";
import FeeService from "../services/FeeService";

const tableColumns = [];
const tableData = [
];

export default {
  components: {
    Card,
    FeeTable,
  },
  data() {
    return {
      fees: [],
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
    async getAllFees(sortBy='feeId',sortOrder='desc',page="0",size="10") {
      try {
        try {
			const searchDTO = {
				sortBy: sortBy, 
				sortOrder: sortOrder, 
				searchQuery: this.searchQuery,
				page: page, 
				size: size
			};
	        let response = await FeeService.getAllFees(searchDTO);
	        if (!response.data.empty) {
		        if (response.data.fees.length) {
					this.fees = response.data.fees;
				}
      			this.totalElements = response.data.totalElements;
      			this.page = response.data.page;
	        }
        } catch (error) {
          console.error("Error fetching fees:", error);
        }
        
      } catch (error) {
        console.error("Error fetching fee details:", error);
      }
    },
  },
  mounted() {
    this.getAllFees();
  },
  created() {
    this.$root.$on('searchQueryForFeesChanged', (searchQuery) => {
    	this.searchQuery = searchQuery;
    	this.getAllFees();
    }),
    this.$root.$on('selectedPageSizeChanged', (selectedPageSizeChanged) => {
    	this.pageSize = selectedPageSizeChanged;
    	this.page = 0;
    	this.getAllFees('feeId', 'desc', this.page, this.pageSize);
    })
  }
};
</script>
<style></style>
