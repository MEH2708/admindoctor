import { NgModule } from '@angular/core';
import { RouterModule, Routes } from '@angular/router';
import { AdminDashboardComponent } from './features/dashboard/admin-dashboard/admin-dashboard.component';
import { SlotManagementComponent } from './features/slots/slot-management/slot-management.component';

const routes: Routes = [
  { path: '', component: AdminDashboardComponent },
  { path: 'slots/:doctorId', component: SlotManagementComponent }
];

@NgModule({
  imports: [RouterModule.forRoot(routes)],
  exports: [RouterModule]
})
export class AppRoutingModule {}
