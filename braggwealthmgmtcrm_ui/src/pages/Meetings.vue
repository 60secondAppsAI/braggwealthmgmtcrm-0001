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
            <meeting-table
            v-if="meetings && meetings.length > 0"
				:title="table1.title"
				:sub-title="table1.subTitle"
				:meetings="meetings"
				:totalElements="totalElements"
				:page="page"
				:columns="table1.columns"
 				@get-all-meetings="getAllMeetings"
             >

            </meeting-table>
          </div>
        </card>
      </div>

    </div>
  </div>
</template>
<script>
import { Card } from "@/components/Card";

import MeetingTable from "@/components/MeetingTable";
import MeetingService from "../services/MeetingService";

const tableColumns = [];
const tableData = [
];

export default {
  components: {
    Card,
    MeetingTable,
  },
  data() {
    return {
      meetings: [],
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
    async getAllMeetings(sortBy='meetingId',sortOrder='desc',page="0",size="10") {
      try {
        try {
			const searchDTO = {
				sortBy: sortBy, 
				sortOrder: sortOrder, 
				searchQuery: this.searchQuery,
				page: page, 
				size: size
			};
	        let response = await MeetingService.getAllMeetings(searchDTO);
	        if (!response.data.empty) {
		        if (response.data.meetings.length) {
					this.meetings = response.data.meetings;
				}
      			this.totalElements = response.data.totalElements;
      			this.page = response.data.page;
	        }
        } catch (error) {
          console.error("Error fetching meetings:", error);
        }
        
      } catch (error) {
        console.error("Error fetching meeting details:", error);
      }
    },
  },
  mounted() {
    this.getAllMeetings();
  },
  created() {
    this.$root.$on('searchQueryForMeetingsChanged', (searchQuery) => {
    	this.searchQuery = searchQuery;
    	this.getAllMeetings();
    }),
    this.$root.$on('selectedPageSizeChanged', (selectedPageSizeChanged) => {
    	this.pageSize = selectedPageSizeChanged;
    	this.page = 0;
    	this.getAllMeetings('meetingId', 'desc', this.page, this.pageSize);
    })
  }
};
</script>
<style></style>
