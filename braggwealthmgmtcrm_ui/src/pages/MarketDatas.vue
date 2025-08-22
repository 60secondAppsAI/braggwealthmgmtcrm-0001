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
            <marketData-table
            v-if="marketDatas && marketDatas.length > 0"
				:title="table1.title"
				:sub-title="table1.subTitle"
				:marketDatas="marketDatas"
				:totalElements="totalElements"
				:page="page"
				:columns="table1.columns"
 				@get-all-market-datas="getAllMarketDatas"
             >

            </marketData-table>
          </div>
        </card>
      </div>

    </div>
  </div>
</template>
<script>
import { Card } from "@/components/Card";

import MarketDataTable from "@/components/MarketDataTable";
import MarketDataService from "../services/MarketDataService";

const tableColumns = [];
const tableData = [
];

export default {
  components: {
    Card,
    MarketDataTable,
  },
  data() {
    return {
      marketDatas: [],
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
    async getAllMarketDatas(sortBy='marketDataId',sortOrder='desc',page="0",size="10") {
      try {
        try {
			const searchDTO = {
				sortBy: sortBy, 
				sortOrder: sortOrder, 
				searchQuery: this.searchQuery,
				page: page, 
				size: size
			};
	        let response = await MarketDataService.getAllMarketDatas(searchDTO);
	        if (!response.data.empty) {
		        if (response.data.marketDatas.length) {
					this.marketDatas = response.data.marketDatas;
				}
      			this.totalElements = response.data.totalElements;
      			this.page = response.data.page;
	        }
        } catch (error) {
          console.error("Error fetching marketDatas:", error);
        }
        
      } catch (error) {
        console.error("Error fetching marketData details:", error);
      }
    },
  },
  mounted() {
    this.getAllMarketDatas();
  },
  created() {
    this.$root.$on('searchQueryForMarketDatasChanged', (searchQuery) => {
    	this.searchQuery = searchQuery;
    	this.getAllMarketDatas();
    }),
    this.$root.$on('selectedPageSizeChanged', (selectedPageSizeChanged) => {
    	this.pageSize = selectedPageSizeChanged;
    	this.page = 0;
    	this.getAllMarketDatas('marketDataId', 'desc', this.page, this.pageSize);
    })
  }
};
</script>
<style></style>
