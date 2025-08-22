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
            <portfolio-table
            v-if="portfolios && portfolios.length > 0"
				:title="table1.title"
				:sub-title="table1.subTitle"
				:portfolios="portfolios"
				:totalElements="totalElements"
				:page="page"
				:columns="table1.columns"
 				@get-all-portfolios="getAllPortfolios"
             >

            </portfolio-table>
          </div>
        </card>
      </div>

    </div>
  </div>
</template>
<script>
import { Card } from "@/components/Card";

import PortfolioTable from "@/components/PortfolioTable";
import PortfolioService from "../services/PortfolioService";

const tableColumns = [];
const tableData = [
];

export default {
  components: {
    Card,
    PortfolioTable,
  },
  data() {
    return {
      portfolios: [],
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
    async getAllPortfolios(sortBy='portfolioId',sortOrder='desc',page="0",size="10") {
      try {
        try {
			const searchDTO = {
				sortBy: sortBy, 
				sortOrder: sortOrder, 
				searchQuery: this.searchQuery,
				page: page, 
				size: size
			};
	        let response = await PortfolioService.getAllPortfolios(searchDTO);
	        if (!response.data.empty) {
		        if (response.data.portfolios.length) {
					this.portfolios = response.data.portfolios;
				}
      			this.totalElements = response.data.totalElements;
      			this.page = response.data.page;
	        }
        } catch (error) {
          console.error("Error fetching portfolios:", error);
        }
        
      } catch (error) {
        console.error("Error fetching portfolio details:", error);
      }
    },
  },
  mounted() {
    this.getAllPortfolios();
  },
  created() {
    this.$root.$on('searchQueryForPortfoliosChanged', (searchQuery) => {
    	this.searchQuery = searchQuery;
    	this.getAllPortfolios();
    }),
    this.$root.$on('selectedPageSizeChanged', (selectedPageSizeChanged) => {
    	this.pageSize = selectedPageSizeChanged;
    	this.page = 0;
    	this.getAllPortfolios('portfolioId', 'desc', this.page, this.pageSize);
    })
  }
};
</script>
<style></style>
