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
            <auditTrail-table
            v-if="auditTrails && auditTrails.length > 0"
				:title="table1.title"
				:sub-title="table1.subTitle"
				:auditTrails="auditTrails"
				:totalElements="totalElements"
				:page="page"
				:columns="table1.columns"
 				@get-all-audit-trails="getAllAuditTrails"
             >

            </auditTrail-table>
          </div>
        </card>
      </div>

    </div>
  </div>
</template>
<script>
import { Card } from "@/components/Card";

import AuditTrailTable from "@/components/AuditTrailTable";
import AuditTrailService from "../services/AuditTrailService";

const tableColumns = [];
const tableData = [
];

export default {
  components: {
    Card,
    AuditTrailTable,
  },
  data() {
    return {
      auditTrails: [],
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
    async getAllAuditTrails(sortBy='auditTrailId',sortOrder='desc',page="0",size="10") {
      try {
        try {
			const searchDTO = {
				sortBy: sortBy, 
				sortOrder: sortOrder, 
				searchQuery: this.searchQuery,
				page: page, 
				size: size
			};
	        let response = await AuditTrailService.getAllAuditTrails(searchDTO);
	        if (!response.data.empty) {
		        if (response.data.auditTrails.length) {
					this.auditTrails = response.data.auditTrails;
				}
      			this.totalElements = response.data.totalElements;
      			this.page = response.data.page;
	        }
        } catch (error) {
          console.error("Error fetching auditTrails:", error);
        }
        
      } catch (error) {
        console.error("Error fetching auditTrail details:", error);
      }
    },
  },
  mounted() {
    this.getAllAuditTrails();
  },
  created() {
    this.$root.$on('searchQueryForAuditTrailsChanged', (searchQuery) => {
    	this.searchQuery = searchQuery;
    	this.getAllAuditTrails();
    }),
    this.$root.$on('selectedPageSizeChanged', (selectedPageSizeChanged) => {
    	this.pageSize = selectedPageSizeChanged;
    	this.page = 0;
    	this.getAllAuditTrails('auditTrailId', 'desc', this.page, this.pageSize);
    })
  }
};
</script>
<style></style>
