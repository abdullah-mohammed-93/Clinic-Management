import { Component, OnInit } from '@angular/core';
import { ClinicApiService } from '../../services/clinic-api.service';

@Component({ selector: 'app-medical-records', templateUrl: './medical-records.component.html', styleUrls: ['./medical-records.component.css'] })
export class MedicalRecordsComponent implements OnInit {
  items: any[] = []; appointments: any[] = []; form: any = this.emptyForm(); editingId: number | null = null; error = '';
  constructor(private api: ClinicApiService) {}
  ngOnInit(): void { this.load(); this.api.getAll('appointments').subscribe({ next: x => this.appointments = x }); }
  emptyForm(): any { return { diagnosis: '', notes: '', prescription: '', recordDate: '', appointmentId: null }; }
  load(): void { this.api.getAll('medical-records').subscribe({ next: x => this.items = x, error: () => this.error = 'Could not load medical records.' }); }
  save(): void {
    this.error = ''; const data: any = { diagnosis: this.form.diagnosis, notes: this.form.notes, prescription: this.form.prescription, recordDate: this.form.recordDate };
    if (!this.editingId) data.appointment = { id: Number(this.form.appointmentId) };
    const request = this.editingId ? this.api.update('medical-records', this.editingId, data) : this.api.create('medical-records', data);
    request.subscribe({ next: () => { this.reset(); this.load(); }, error: () => this.error = 'Could not save medical record. Each appointment can have only one record.' });
  }
  edit(item: any): void { this.editingId = item.id; this.form = { diagnosis: item.diagnosis, notes: item.notes || '', prescription: item.prescription || '', recordDate: item.recordDate, appointmentId: item.appointment?.id }; }
  remove(id: number): void { if (confirm('Delete this medical record?')) this.api.delete('medical-records', id).subscribe({ next: () => this.load(), error: () => this.error = 'Could not delete medical record.' }); }
  reset(): void { this.editingId = null; this.form = this.emptyForm(); }
}
