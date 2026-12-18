import { Component, OnInit } from '@angular/core';
import { ClinicApiService } from '../../services/clinic-api.service';

@Component({ selector: 'app-appointments', templateUrl: './appointments.component.html', styleUrls: ['./appointments.component.css'] })
export class AppointmentsComponent implements OnInit {
  items: any[] = []; patients: any[] = []; doctors: any[] = []; form: any = this.emptyForm(); editingId: number | null = null; error = '';
  constructor(private api: ClinicApiService) {}
  ngOnInit(): void { this.load(); this.api.getAll('patients').subscribe({ next: x => this.patients = x }); this.api.getAll('doctors').subscribe({ next: x => this.doctors = x }); }
  emptyForm(): any { return { appointmentDate: '', appointmentTime: '', status: 'PENDING', patientId: null, doctorId: null }; }
  load(): void { this.api.getAll('appointments').subscribe({ next: x => this.items = x, error: () => this.error = 'Could not load appointments.' }); }
  save(): void {
    this.error = ''; const data: any = { appointmentDate: this.form.appointmentDate, appointmentTime: this.form.appointmentTime, status: this.form.status };
    if (!this.editingId) { data.patient = { id: Number(this.form.patientId) }; data.doctor = { id: Number(this.form.doctorId) }; }
    else { data.patient = { id: Number(this.form.patientId) }; data.doctor = { id: Number(this.form.doctorId) }; }
    const request = this.editingId ? this.api.update('appointments', this.editingId, data) : this.api.create('appointments', data);
    request.subscribe({ next: () => { this.reset(); this.load(); }, error: () => this.error = 'Could not save appointment. Check the patient, doctor, date and time.' });
  }
  edit(item: any): void { this.editingId = item.id; this.form = { appointmentDate: item.appointmentDate, appointmentTime: item.appointmentTime, status: item.status, patientId: item.patient?.id, doctorId: item.doctor?.id }; }
  cancel(id: number): void { if (confirm('Cancel this appointment?')) this.api.cancelAppointment(id).subscribe({ next: () => this.load(), error: () => this.error = 'Could not cancel appointment.' }); }
  remove(id: number): void { if (confirm('Delete this appointment?')) this.api.delete('appointments', id).subscribe({ next: () => this.load(), error: () => this.error = 'Could not delete appointment.' }); }
  reset(): void { this.editingId = null; this.form = this.emptyForm(); }
}
