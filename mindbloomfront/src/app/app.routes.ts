import { Routes } from '@angular/router';
import { HomeComponent } from './home/home.component';
import { IndexComponent } from './index/index.component';
import { StatsComponent } from './stats/stats.component';
import { UserloginComponent } from './userlogin/userlogin.component';
import { AdminloginComponent } from './adminlogin/adminlogin.component';
import { ActivitiesComponent } from './activities/activities.component';
import { SummaryComponent } from './summary/summary.component';
import { EntriesComponent } from './entries/entries.component';
import { MoodcountComponent } from './moodcount/moodcount.component';
import { LogoutComponent } from './logout/logout.component';
import { FeedbackComponent } from './feedback/feedback.component';



export const routes: Routes = [
  { path: '', component: HomeComponent },
  { path: 'index', component: IndexComponent },
  { path: 'stats', component: StatsComponent },
  { path: 'userlogin', component: UserloginComponent },
  { path: 'adminlogin', component: AdminloginComponent },
  { path: 'activities', component: ActivitiesComponent },
  { path: 'summary', component: SummaryComponent },
  { path: 'entries', component: EntriesComponent },
  { path: 'moodcount', component: MoodcountComponent },
  { path: 'logout', component: LogoutComponent },
  { path: 'feedback', component: FeedbackComponent }
];


