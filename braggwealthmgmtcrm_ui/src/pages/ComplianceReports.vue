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
            <complianceReport-table
            v-if="complianceReports && complianceReports.length > 0"
				:title="table1.title"
				:sub-title="table1.subTitle"
				:complianceReports="complianceReports"
				:totalElements="totalElements"
				:page="page"
				:columns="table1.columns"
 				@get-all-compliance-reports="getAllComplianceReports"
             >

            </complianceReport-table>
          </div>
        </card>
      </div>

    </div>
  </div>
</template>
<script>
import { Card } from "@/components/Card";

import ComplianceReportTable from "@/components/ComplianceReportTable";
import ComplianceReportService from "../services/ComplianceReportService";

const tableColumns = [];
const tableData = [
];

export default {
  components: {
    Card,
    ComplianceReportTable,
  },
  data() {
    return {
      complianceReports: [],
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
    async getAllComplianceReports(sortBy='complianceReportId',sortOrder='desc',page="0",size="10") {
      try {
        try {
			const searchDTO = {
				sortBy: sortBy, 
				sortOrder: sortOrder, 
				searchQuery: this.searchQuery,
				page: page, 
				size: size
			};
	        let response = await ComplianceReportService.getAllComplianceReports(searchDTO);
	        if (!response.data.empty) {
		        if (response.data.complianceReports.length) {
					this.complianceReports = response.data.complianceReports;
				}
      			this.totalElements = response.data.totalElements;
      			this.page = response.data.page;
	        }
        } catch (error) {
          console.error("Error fetching complianceReports:", error);
        }
        
      } catch (error) {
        console.error("Error fetching complianceReport details:", error);
      }
    },
  },
  mounted() {
    this.getAllComplianceReports();
  },
  created() {
    this.$root.$on('searchQueryForComplianceReportsChanged', (searchQuery) => {
    	this.searchQuery = searchQuery;
    	this.getAllComplianceReports();
    }),
    this.$root.$on('selectedPageSizeChanged', (selectedPageSizeChanged) => {
    	this.pageSize = selectedPageSizeChanged;
    	this.page = 0;
    	this.getAllComplianceReports('complianceReportId', 'desc', this.page, this.pageSize);
    })
  }
};
</script>
<style></style>
