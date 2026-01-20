import { Component, OnInit } from '@angular/core';
import { Router } from '@angular/router';
import { DoctorService } from '../../../services/doctor.service';

@Component({
  selector: 'app-admin-dashboard',
  templateUrl: './admin-dashboard.component.html'
})
export class AdminDashboardComponent implements OnInit {

  doctors: any[] = [];

  constructor(
    private doctorService: DoctorService,
    private router: Router
  ) {}

  ngOnInit(): void {
    console.log('Dashboard init called');
    this.loadDoctors();
  }

  loadDoctors(): void {
    console.log('Calling doctors API...');
    this.doctorService.getDoctors().subscribe({
      next: (data: any[]) => {
        console.log('Doctors received:', data);
        this.doctors = data;
      },
      error: (err: any) => {
        console.error('Doctor API failed', err);
      }
    });
  }

  manageSlots(doctorId: string): void {
    this.router.navigate(['/slots', doctorId]);
  }
}
