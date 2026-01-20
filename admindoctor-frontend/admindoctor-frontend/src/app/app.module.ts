import { NgModule } from '@angular/core';
import { BrowserModule } from '@angular/platform-browser';
import { FormsModule } from '@angular/forms';   // ✅ ADD THIS
import { HttpClientModule } from '@angular/common/http';
import { BrowserAnimationsModule } from '@angular/platform-browser/animations';

import { AppComponent } from './app.component';
import { AppRoutingModule } from './app-routing.module';

// components
import { AdminDashboardComponent } from './features/dashboard/admin-dashboard/admin-dashboard.component';
import { SlotManagementComponent } from './features/slots/slot-management/slot-management.component';
import { CreateSlotDialogComponent } from './features/slots/create-slot-dialog/create-slot-dialog.component';
import { RescheduleSlotDialogComponent } from './features/slots/reschedule-slot-dialog/reschedule-slot-dialog.component';

@NgModule({
  declarations: [
    AppComponent,
    AdminDashboardComponent,
    SlotManagementComponent,
    CreateSlotDialogComponent,
    RescheduleSlotDialogComponent
  ],
  imports: [
    BrowserModule,
    BrowserAnimationsModule,
    HttpClientModule,
    FormsModule,              // ✅ THIS FIXES ngModel
    AppRoutingModule
  ],
  bootstrap: [AppComponent]
})
export class AppModule {}

