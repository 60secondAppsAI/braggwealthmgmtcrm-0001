
<template>
  <div class="content">
    <div class="row">

		<div class="col-8"></div>
	       <div class="col-auto search-col-div">
	        <!-- Header Search Input -->
	        <a-input-search class="header-search" :class="searchLoading ? 'loading' : ''" placeholder="Search by appName, databaseName, appDescription, UI stack, API stack…"
	          @search="onSearch" :loading='searchLoading' v-model="searchQuery">
	          <svg slot="prefix" width="16" height="16" viewBox="0 0 20 20" fill="none" xmlns="http://www.w3.org/2000/svg">
	            <path fill-rule="evenodd" clip-rule="evenodd"
	              d="M8 4C5.79086 4 4 5.79086 4 8C4 10.2091 5.79086 12 8 12C10.2091 12 12 10.2091 12 8C12 5.79086 10.2091 4 8 4ZM2 8C2 4.68629 4.68629 2 8 2C11.3137 2 14 4.68629 14 8C14 9.29583 13.5892 10.4957 12.8907 11.4765L17.7071 16.2929C18.0976 16.6834 18.0976 17.3166 17.7071 17.7071C17.3166 18.0976 16.6834 18.0976 16.2929 17.7071L11.4765 12.8907C10.4957 13.5892 9.29583 14 8 14C4.68629 14 2 11.3137 2 8Z"
	              fill="#111827" />
	          </svg>
	        </a-input-search>
	        <!-- / Header Search Input -->
	      </div>
		</div>

      <div class="col-12">
        <card>
          <template slot="header">
            <div class="row justify-content-between align-items-between mx-3">

              <h5 class="card-title">Advisors</h5>
              
              <div>
                  <base-button class="btn btn-primary" @click="modalAdvisors = true">Add</base-button>
	              <base-button class="btn btn-primary" @click="toggleView">Toggle View</base-button>
              </div>
              
              <modal :show.sync="modalAdvisors">
                <template slot="header">
                  <h5 class="modal-title" id="exampleModalLabel">Add Advisor</h5>
                </template>
                <div>
                  <form @submit.prevent>
  <base-input label="AdvisorId" type="text" placeholder="Enter AdvisorId" v-model="advisorToAdd.advisorId"></base-input>
  <base-input label="FirstName" type="text" placeholder="Enter FirstName" v-model="advisorToAdd.firstName"></base-input>
  <base-input label="LastName" type="text" placeholder="Enter LastName" v-model="advisorToAdd.lastName"></base-input>
  <base-input label="Email" type="text" placeholder="Enter Email" v-model="advisorToAdd.email"></base-input>
  <base-input label="Phone" type="text" placeholder="Enter Phone" v-model="advisorToAdd.phone"></base-input>
  <base-input label="Specialty" type="text" placeholder="Enter Specialty" v-model="advisorToAdd.specialty"></base-input>
                  </form>
                </div>
                <template slot="footer">
                  <base-button type="primary" @click="handleAddSubmitted()">Save</base-button>
                </template>
              </modal>
            </div>
          </template>
<div>
          <span class="table-title">Advisors</span>
          <span>({{this.totalElements}})</span>
          <span><a-pagination
				      :current="pagination.current"
				      :total="pagination.total"
				      :pageSize="pagination.pageSize"
				      @change="onTableChange"
				      show-size-changer
				      :pageSizeOptions="['5','10', '20', '30', '40']"
				      @showSizeChange="handleSizeChange"
				    /></span>
</div>
			<div class="toggle-view">
				<base-button class="btn btn-primary" @click="toggleView">Toggle View</base-button>
			</div>

          <!-- Conditionally render the view based on the 'isTableView' flag -->
          <div v-if="isTableView">
            <!-- Render the existing Table View -->
            <a-table :columns="columnsBound" :data-source="advisors" :row-key="record => record.AdvisorId" :pagination="false"
              :loading="searchLoading" @change="onTableChange" :scroll="{ x: 'max-content' }">

	              <template slot="advisorId" slot-scope="dataIndex">
	              	<router-link  :to="`/advisor/${dataIndex}`"><a >{{ dataIndex }}</a></router-link>
	              </template>



             <template slot="lastModified" slot-scope="dataIndex">
              	{{ formatTime(dataIndex) }}
              </template>
              <template slot="createdOn" slot-scope="dataIndex">
              	{{ formatTime(dataIndex) }}
              </template>
              <template slot="endedOn" slot-scope="dataIndex">
              	{{ formatTime(dataIndex) }}
              </template>
              <template slot="blackOutStartDate" slot-scope="dataIndex">
              	{{ formatDate(dataIndex) }}
              </template>
            </a-table>
          </div>
          <div v-else>
            <!-- Render the Picture View  -->
            <AdvisorPictureView :advisors="advisors" />
          </div>

        </card>
      </div>
    </div>

  </div>
</template>

<script>
import Modal from "@/components/Modal";
import BaseButton from "@/components/BaseButton";
import BaseInput from "@/components/BaseInput";
import NotificationTemplate from "@/pages/Notifications/NotificationTemplate";
import { Card } from "@/components/Card";
import AdvisorService from "../services/AdvisorService";
import { ASelect, ASelectOption, AButton, Table, Pagination } from "ant-design-vue";
import AdvisorPictureView from './AdvisorPictureView.vue';
import { formatDate, formatTime, formatCurrency, buildColumnsBound, toggleView, onTableChange, handleSizeChange, initializeColumns } from "@/utils/tvHelpers";


const advisorsColumns = [
  "advisorId",
  "advisorId"
]

export default {
  props: {
    advisors: {
      type: Array,
      required: true,
    },
    totalElements: {
      type: Number,
      required: true,
    },
    page: {
      type: Number,
      required: true,
    },
  },
  components: {
    Card,
    Modal,
    BaseButton,
    BaseInput,
    Table,

    Pagination,
    AdvisorPictureView
  },

  data() {
    return {
      modalAdvisors: false,
        isTableView: false,

      columns: [
        {
          title: 'Advisor Id',
		dataIndex: 'advisorId',
          visible: true,
          scopedSlots: { customRender: 'advisorId' },
          sorter: true
          //sorter: (a, b) => a.advisorId - b.advisorId,
          //sorter: (a, b) => a.advisorId.localeCompare(b.advisorId),
        },
        {
          title: 'First Name',
		dataIndex: 'firstName',
          visible: true,
          scopedSlots: { customRender: 'firstName' },
          sorter: true
          //sorter: (a, b) => a.firstName - b.firstName,
          //sorter: (a, b) => a.firstName.localeCompare(b.firstName),
        },
        {
          title: 'Last Name',
		dataIndex: 'lastName',
          visible: true,
          scopedSlots: { customRender: 'lastName' },
          sorter: true
          //sorter: (a, b) => a.lastName - b.lastName,
          //sorter: (a, b) => a.lastName.localeCompare(b.lastName),
        },
        {
          title: 'Email',
		dataIndex: 'email',
          visible: true,
          scopedSlots: { customRender: 'email' },
          sorter: true
          //sorter: (a, b) => a.email - b.email,
          //sorter: (a, b) => a.email.localeCompare(b.email),
        },
        {
          title: 'Phone',
		dataIndex: 'phone',
          visible: true,
          scopedSlots: { customRender: 'phone' },
          sorter: true
          //sorter: (a, b) => a.phone - b.phone,
          //sorter: (a, b) => a.phone.localeCompare(b.phone),
        },
        {
          title: 'Specialty',
		dataIndex: 'specialty',
          visible: true,
          scopedSlots: { customRender: 'specialty' },
          sorter: true
          //sorter: (a, b) => a.specialty - b.specialty,
          //sorter: (a, b) => a.specialty.localeCompare(b.specialty),
        },
      ],
			pagination: {
				current: 1,
				pageSize: 10,
				total: 0,
				showSizeChanger: true,
				showQuickJumper: true,
				showTotal: (total) => `Total ${total} advisors`,
			},

			advisors: [],
			advisorToAdd: {},

			advisorsTable: {
				columns: [...advisorsColumns],
				data: [],
			},

			// New properties for sorting and searching
			sortBy: 'createDate',           // Column to sort by
			sortOrder: 'desc',     // Sort order (asc or desc)
			searchQuery: '',      // Search query
			searchLoading: false, // Initialize searchLoading property

			requestPageSize: null,
			requestPage: null,
		};
	},

	watch: {
		searchQuery: {
			handler: "handleSearchQueryChanged", // Call the fetchData method when searchQuery changes
			immediate: true, // Trigger immediately when the component is mounted
		},
		page(newPage) {
			this.pagination.current = newPage;
		},
		totalElements(newTotal) {
			this.pagination.total = newTotal;
		},
		pageSize(newSize) {
			this.pagination.pageSize = newSize;
		},
	},

	methods: {

		formatDate,
		formatTime,
	    formatCurrency,
		onTableChange,
		handleSizeChange,
		toggleView,
		initializeColumns,
  
		handleSearchQueryChanged() {
			console.log("handleSearchQueryChanged CALLED FROM @search")
			this.$root.$emit('searchQueryForAdvisorsChanged', this.searchQuery);
		},
		onSearch(value) {
			console.log(value);
			this.searchQuery = value; // Update searchQuery when the user types
		},

		async renderAdvisorsTable() {
			this.searchLoading = true; // Set searchLoading to true while fetching data
			this.searchLoading = false;
			
			this.pagination.total = this.totalElements;
			this.pagination.current = this.page;
			
			let advisorsTableData = [];
			for (let i = 0; i < this.advisors.length; i++) {
				advisorsTableData.push({
					id: i,
					advisorId: this.advisors[i].advisorId,
					advisorId: this.advisors[i].advisorId,
				});
			}
			this.searchLoading = false;
		},

		async emitPageRequest() {
			this.$emit('get-all-advisors', this.sortBy, this.sortOrder, this.requestPage, this.requestPageSize);
		},

	    routingToClientDetail(id) {
	      this.$router.push({ name: 'ClientDetail', params: { clientId: id.toString() }})
	    },
	    routingToAdvisorDetail(id) {
	      this.$router.push({ name: 'AdvisorDetail', params: { advisorId: id.toString() }})
	    },
	    routingToPortfolioDetail(id) {
	      this.$router.push({ name: 'PortfolioDetail', params: { portfolioId: id.toString() }})
	    },
	    routingToInvestmentDetail(id) {
	      this.$router.push({ name: 'InvestmentDetail', params: { investmentId: id.toString() }})
	    },
	    routingToMarketDataDetail(id) {
	      this.$router.push({ name: 'MarketDataDetail', params: { marketDataId: id.toString() }})
	    },
	    routingToTransactionDetail(id) {
	      this.$router.push({ name: 'TransactionDetail', params: { transactionId: id.toString() }})
	    },
	    routingToFeeDetail(id) {
	      this.$router.push({ name: 'FeeDetail', params: { feeId: id.toString() }})
	    },
	    routingToComplianceReportDetail(id) {
	      this.$router.push({ name: 'ComplianceReportDetail', params: { complianceReportId: id.toString() }})
	    },
	    routingToContactLogDetail(id) {
	      this.$router.push({ name: 'ContactLogDetail', params: { contactLogId: id.toString() }})
	    },
	    routingToTaskDetail(id) {
	      this.$router.push({ name: 'TaskDetail', params: { taskId: id.toString() }})
	    },
	    routingToGoalDetail(id) {
	      this.$router.push({ name: 'GoalDetail', params: { goalId: id.toString() }})
	    },
	    routingToDocumentDetail(id) {
	      this.$router.push({ name: 'DocumentDetail', params: { documentId: id.toString() }})
	    },
	    routingToMeetingDetail(id) {
	      this.$router.push({ name: 'MeetingDetail', params: { meetingId: id.toString() }})
	    },
	    routingToNotificationDetail(id) {
	      this.$router.push({ name: 'NotificationDetail', params: { notificationId: id.toString() }})
	    },
	    routingToUserDetail(id) {
	      this.$router.push({ name: 'UserDetail', params: { userId: id.toString() }})
	    },
	    routingToSubscriptionDetail(id) {
	      this.$router.push({ name: 'SubscriptionDetail', params: { subscriptionId: id.toString() }})
	    },
	    routingToNoteDetail(id) {
	      this.$router.push({ name: 'NoteDetail', params: { noteId: id.toString() }})
	    },
	    routingToAccessLogDetail(id) {
	      this.$router.push({ name: 'AccessLogDetail', params: { accessLogId: id.toString() }})
	    },
	    routingToEventDetail(id) {
	      this.$router.push({ name: 'EventDetail', params: { eventId: id.toString() }})
	    },
	    routingToAuditTrailDetail(id) {
	      this.$router.push({ name: 'AuditTrailDetail', params: { auditTrailId: id.toString() }})
	    },
    
		async handleAddSubmitted() {
	      this.modalAdvisors = false;
	
	      const currentDate = new Date().getTime();
	      this.advisorToAdd.created = currentDate;
	
	      const jsonData = JSON.stringify(this.advisorToAdd);
	      console.log(jsonData);
	      
	      const res = await AdvisorService.addAdvisor(jsonData);
	
	      if (res.status === 200) {
	        this.$notify({
	          component: NotificationTemplate,
	          icon: "tim-icons icon-bell-55",
	          type: "success",
	          timeout: 3000,
	        });
	      }
		},
	},
	computed: {
	    columnsBound() {
	      return buildColumnsBound(this.columns, this.sortBy, this.sortOrder);
	    }
	},
	mounted() {
	  	this.initializeColumns();
	    this.renderAdvisorsTable();
	}
};
</script>

<style>
.modal-dialog {
  margin-top: -300px;
}
.ant-table-row  {
	text-align: center;
}
.ant-table-thead th span {
	text-align: center;
	width: 100%
}
.ant-table-fixed td span {
    text-align: center;
}

.table-title {
	font-size: 1.75rem;
	font-weight: bold;
	font-style: italic;
	color: rgb(52, 152, 219); 
	text-align: left;
	padding: 0px 15px;
}

.advisor-link {
	color: #11ba81;
}

</style>
