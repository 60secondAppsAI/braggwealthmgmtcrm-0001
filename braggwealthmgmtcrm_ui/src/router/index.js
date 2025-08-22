import Vue from "vue";
import VueRouter from "vue-router";
import DefaultLayout from "@/layouts/DefaultLayout.vue";
import MyDashboard from  '@/pages/MyDashboard.vue';
import Clients from  '@/pages/Clients.vue';
import ClientDetail from  '@/pages/ClientDetail.vue';
import Advisors from  '@/pages/Advisors.vue';
import AdvisorDetail from  '@/pages/AdvisorDetail.vue';
import Portfolios from  '@/pages/Portfolios.vue';
import PortfolioDetail from  '@/pages/PortfolioDetail.vue';
import Investments from  '@/pages/Investments.vue';
import InvestmentDetail from  '@/pages/InvestmentDetail.vue';
import MarketDatas from  '@/pages/MarketDatas.vue';
import MarketDataDetail from  '@/pages/MarketDataDetail.vue';
import Transactions from  '@/pages/Transactions.vue';
import TransactionDetail from  '@/pages/TransactionDetail.vue';
import Fees from  '@/pages/Fees.vue';
import FeeDetail from  '@/pages/FeeDetail.vue';
import ComplianceReports from  '@/pages/ComplianceReports.vue';
import ComplianceReportDetail from  '@/pages/ComplianceReportDetail.vue';
import ContactLogs from  '@/pages/ContactLogs.vue';
import ContactLogDetail from  '@/pages/ContactLogDetail.vue';
import Tasks from  '@/pages/Tasks.vue';
import TaskDetail from  '@/pages/TaskDetail.vue';
import Goals from  '@/pages/Goals.vue';
import GoalDetail from  '@/pages/GoalDetail.vue';
import Documents from  '@/pages/Documents.vue';
import DocumentDetail from  '@/pages/DocumentDetail.vue';
import Meetings from  '@/pages/Meetings.vue';
import MeetingDetail from  '@/pages/MeetingDetail.vue';
import Notifications from  '@/pages/Notifications.vue';
import NotificationDetail from  '@/pages/NotificationDetail.vue';
import Users from  '@/pages/Users.vue';
import UserDetail from  '@/pages/UserDetail.vue';
import Subscriptions from  '@/pages/Subscriptions.vue';
import SubscriptionDetail from  '@/pages/SubscriptionDetail.vue';
import Notes from  '@/pages/Notes.vue';
import NoteDetail from  '@/pages/NoteDetail.vue';
import AccessLogs from  '@/pages/AccessLogs.vue';
import AccessLogDetail from  '@/pages/AccessLogDetail.vue';
import Events from  '@/pages/Events.vue';
import EventDetail from  '@/pages/EventDetail.vue';
import AuditTrails from  '@/pages/AuditTrails.vue';
import AuditTrailDetail from  '@/pages/AuditTrailDetail.vue';

Vue.use(VueRouter);

const routes = [
  {
    path: "/",
    name: "home",
    component: () => import("../views/HomeView.vue"),
			redirect: '/clients',
																				  },
  
  {
    path: '/mydashboard',
    name: 'MyDashboard',
    layout: DefaultLayout,
    component: MyDashboard,
    meta: { hideHeader: false },
  },
 

	{
		path: '/clients',
		name: 'Clients',
		layout: DefaultLayout,
		component: Clients,
	},
	{
	    path: '/client/:clientId', 
	    name: 'ClientDetail',
		layout: DefaultLayout,
	    component: ClientDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/advisors',
		name: 'Advisors',
		layout: DefaultLayout,
		component: Advisors,
	},
	{
	    path: '/advisor/:advisorId', 
	    name: 'AdvisorDetail',
		layout: DefaultLayout,
	    component: AdvisorDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/portfolios',
		name: 'Portfolios',
		layout: DefaultLayout,
		component: Portfolios,
	},
	{
	    path: '/portfolio/:portfolioId', 
	    name: 'PortfolioDetail',
		layout: DefaultLayout,
	    component: PortfolioDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/investments',
		name: 'Investments',
		layout: DefaultLayout,
		component: Investments,
	},
	{
	    path: '/investment/:investmentId', 
	    name: 'InvestmentDetail',
		layout: DefaultLayout,
	    component: InvestmentDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/marketDatas',
		name: 'MarketDatas',
		layout: DefaultLayout,
		component: MarketDatas,
	},
	{
	    path: '/marketData/:marketDataId', 
	    name: 'MarketDataDetail',
		layout: DefaultLayout,
	    component: MarketDataDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/transactions',
		name: 'Transactions',
		layout: DefaultLayout,
		component: Transactions,
	},
	{
	    path: '/transaction/:transactionId', 
	    name: 'TransactionDetail',
		layout: DefaultLayout,
	    component: TransactionDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/fees',
		name: 'Fees',
		layout: DefaultLayout,
		component: Fees,
	},
	{
	    path: '/fee/:feeId', 
	    name: 'FeeDetail',
		layout: DefaultLayout,
	    component: FeeDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/complianceReports',
		name: 'ComplianceReports',
		layout: DefaultLayout,
		component: ComplianceReports,
	},
	{
	    path: '/complianceReport/:complianceReportId', 
	    name: 'ComplianceReportDetail',
		layout: DefaultLayout,
	    component: ComplianceReportDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/contactLogs',
		name: 'ContactLogs',
		layout: DefaultLayout,
		component: ContactLogs,
	},
	{
	    path: '/contactLog/:contactLogId', 
	    name: 'ContactLogDetail',
		layout: DefaultLayout,
	    component: ContactLogDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/tasks',
		name: 'Tasks',
		layout: DefaultLayout,
		component: Tasks,
	},
	{
	    path: '/task/:taskId', 
	    name: 'TaskDetail',
		layout: DefaultLayout,
	    component: TaskDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/goals',
		name: 'Goals',
		layout: DefaultLayout,
		component: Goals,
	},
	{
	    path: '/goal/:goalId', 
	    name: 'GoalDetail',
		layout: DefaultLayout,
	    component: GoalDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/documents',
		name: 'Documents',
		layout: DefaultLayout,
		component: Documents,
	},
	{
	    path: '/document/:documentId', 
	    name: 'DocumentDetail',
		layout: DefaultLayout,
	    component: DocumentDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/meetings',
		name: 'Meetings',
		layout: DefaultLayout,
		component: Meetings,
	},
	{
	    path: '/meeting/:meetingId', 
	    name: 'MeetingDetail',
		layout: DefaultLayout,
	    component: MeetingDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/notifications',
		name: 'Notifications',
		layout: DefaultLayout,
		component: Notifications,
	},
	{
	    path: '/notification/:notificationId', 
	    name: 'NotificationDetail',
		layout: DefaultLayout,
	    component: NotificationDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/users',
		name: 'Users',
		layout: DefaultLayout,
		component: Users,
	},
	{
	    path: '/user/:userId', 
	    name: 'UserDetail',
		layout: DefaultLayout,
	    component: UserDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/subscriptions',
		name: 'Subscriptions',
		layout: DefaultLayout,
		component: Subscriptions,
	},
	{
	    path: '/subscription/:subscriptionId', 
	    name: 'SubscriptionDetail',
		layout: DefaultLayout,
	    component: SubscriptionDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/notes',
		name: 'Notes',
		layout: DefaultLayout,
		component: Notes,
	},
	{
	    path: '/note/:noteId', 
	    name: 'NoteDetail',
		layout: DefaultLayout,
	    component: NoteDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/accessLogs',
		name: 'AccessLogs',
		layout: DefaultLayout,
		component: AccessLogs,
	},
	{
	    path: '/accessLog/:accessLogId', 
	    name: 'AccessLogDetail',
		layout: DefaultLayout,
	    component: AccessLogDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/events',
		name: 'Events',
		layout: DefaultLayout,
		component: Events,
	},
	{
	    path: '/event/:eventId', 
	    name: 'EventDetail',
		layout: DefaultLayout,
	    component: EventDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/auditTrails',
		name: 'AuditTrails',
		layout: DefaultLayout,
		component: AuditTrails,
	},
	{
	    path: '/auditTrail/:auditTrailId', 
	    name: 'AuditTrailDetail',
		layout: DefaultLayout,
	    component: AuditTrailDetail,
	    props: true // Pass route params as props to the component
  	},
];

const router = new VueRouter({
  mode: "hash",
  base: process.env.BASE_URL,
  routes,
});

export default router;
