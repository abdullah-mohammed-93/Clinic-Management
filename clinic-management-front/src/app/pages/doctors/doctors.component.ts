import { Component, OnInit } from '@angular/core';
import { ClinicApiService } from '../../services/clinic-api.service';

@Component({ selector: 'app-doctors', templateUrl: './doctors.component.html', styleUrls: ['./doctors.component.css'] })
export class DoctorsComponent implements OnInit {
  items: any[] = []; departments: any[] = []; form: any = this.emptyForm(); editingId: number | null = null; error = '';
  readonly suggestedDoctorNames = ['Ahmed Hassan', 'Mohamed Ali', 'Mahmoud Ibrahim', 'Omar Mostafa', 'Youssef Khaled', 'Mariam Ahmed', 'Nour Mohamed', 'Sara Mahmoud'];
  constructor(private api: ClinicApiService) {}
  ngOnInit(): void { this.load(); this.api.getAll('departments').subscribe({ next: x => this.departments = x }); }
  emptyForm(): any { return { name: '', email: '', phone: '', consultationFee: 0, departmentId: null }; }
  load(): void { this.api.getAll('doctors').subscribe({ next: x => this.items = x, error: () => this.error = 'Could not load doctors.' }); }
  save(): void {
    this.error = '';
    if (this.form.consultationFee === null || this.form.consultationFee === '' || Number(this.form.consultationFee) < 0) {
      this.error = 'Consultation fee cannot be negative.';
      return;
    }
    const data = { name: this.form.name, email: this.form.email, phone: this.form.phone, consultationFee: this.form.consultationFee, department: { id: Number(this.form.departmentId) } };
    const request = this.editingId ? this.api.update('doctors', this.editingId, data) : this.api.create('doctors', data);
    request.subscribe({ next: () => { this.reset(); this.load(); }, error: () => this.error = 'Could not save doctor. Check the department and entered data.' });
  }
  edit(item: any): void { this.editingId = item.id; this.form = { name: item.name, email: item.email || '', phone: item.phone || '', consultationFee: item.consultationFee, departmentId: item.department?.id }; }
  remove(id: number): void { if (confirm('Delete this doctor?')) this.api.delete('doctors', id).subscribe({ next: () => this.load(), error: () => this.error = 'Cannot delete this doctor while appointments are linked to it.' }); }
  reset(): void { this.editingId = null; this.form = this.emptyForm(); }
}
