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
            <goal-table
            v-if="goals && goals.length > 0"
				:title="table1.title"
				:sub-title="table1.subTitle"
				:goals="goals"
				:totalElements="totalElements"
				:page="page"
				:columns="table1.columns"
 				@get-all-goals="getAllGoals"
             >

            </goal-table>
          </div>
        </card>
      </div>

    </div>
  </div>
</template>
<script>
import { Card } from "@/components/Card";

import GoalTable from "@/components/GoalTable";
import GoalService from "../services/GoalService";

const tableColumns = [];
const tableData = [
];

export default {
  components: {
    Card,
    GoalTable,
  },
  data() {
    return {
      goals: [],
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
    async getAllGoals(sortBy='goalId',sortOrder='desc',page="0",size="10") {
      try {
        try {
			const searchDTO = {
				sortBy: sortBy, 
				sortOrder: sortOrder, 
				searchQuery: this.searchQuery,
				page: page, 
				size: size
			};
	        let response = await GoalService.getAllGoals(searchDTO);
	        if (!response.data.empty) {
		        if (response.data.goals.length) {
					this.goals = response.data.goals;
				}
      			this.totalElements = response.data.totalElements;
      			this.page = response.data.page;
	        }
        } catch (error) {
          console.error("Error fetching goals:", error);
        }
        
      } catch (error) {
        console.error("Error fetching goal details:", error);
      }
    },
  },
  mounted() {
    this.getAllGoals();
  },
  created() {
    this.$root.$on('searchQueryForGoalsChanged', (searchQuery) => {
    	this.searchQuery = searchQuery;
    	this.getAllGoals();
    }),
    this.$root.$on('selectedPageSizeChanged', (selectedPageSizeChanged) => {
    	this.pageSize = selectedPageSizeChanged;
    	this.page = 0;
    	this.getAllGoals('goalId', 'desc', this.page, this.pageSize);
    })
  }
};
</script>
<style></style>
