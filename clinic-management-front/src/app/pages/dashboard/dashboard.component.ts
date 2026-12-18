import { Component, OnInit } from '@angular/core';
import { forkJoin } from 'rxjs';
import { ClinicApiService } from '../../services/clinic-api.service';
import { AuthService } from '../../services/auth.service';

@Component({ selector: 'app-dashboard', templateUrl: './dashboard.component.html', styleUrls: ['./dashboard.component.css'] })
export class DashboardComponent implements OnInit {
  userName = '';
  counts = { patients: 0, doctors: 0, departments: 0, appointments: 0 };
  loading = true;

  constructor(private api: ClinicApiService, private auth: AuthService) {}

  ngOnInit(): void {
    this.userName = this.auth.getUser()?.name || 'Clinic Admin';
    forkJoin({
      patients: this.api.getAll('patients'),
      doctors: this.api.getAll('doctors'),
      departments: this.api.getAll('departments'),
      appointments: this.api.getAll('appointments')
    }).subscribe({
      next: data => {
        this.counts = { patients: data.patients.length, doctors: data.doctors.length, departments: data.departments.length, appointments: data.appointments.length };
        this.loading = false;
      },
      error: () => { this.loading = false; }
    });
  }
}
