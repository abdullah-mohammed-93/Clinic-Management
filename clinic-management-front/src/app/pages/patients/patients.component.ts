import { Component, OnInit } from '@angular/core';
import { ClinicApiService } from '../../services/clinic-api.service';

@Component({ selector: 'app-patients', templateUrl: './patients.component.html', styleUrls: ['./patients.component.css'] })
export class PatientsComponent implements OnInit {
  items: any[] = []; form: any = this.emptyForm(); editingId: number | null = null; error = '';
  constructor(private api: ClinicApiService) {}
  ngOnInit(): void { this.load(); }
  emptyForm(): any { return { name: '', email: '', phone: '', age: null, gender: 'MALE' }; }
  load(): void { this.api.getAll('patients').subscribe({ next: x => this.items = x, error: () => this.error = 'Could not load patients.' }); }
  save(): void {
    this.error = '';
    if (this.form.age !== null && this.form.age !== '' && Number(this.form.age) < 0) {
      this.error = 'Age cannot be negative.';
      return;
    }
    const request = this.editingId ? this.api.update('patients', this.editingId, this.form) : this.api.create('patients', this.form);
    request.subscribe({ next: () => { this.reset(); this.load(); }, error: () => this.error = 'Could not save patient. Check the entered data.' });
  }
  edit(item: any): void { this.editingId = item.id; this.form = { name: item.name, email: item.email || '', phone: item.phone || '', age: item.age, gender: item.gender || 'MALE' }; }
  remove(id: number): void { if (confirm('Delete this patient?')) this.api.delete('patients', id).subscribe({ next: () => this.load(), error: () => this.error = 'Cannot delete this patient while appointments are linked to it.' }); }
  reset(): void { this.editingId = null; this.form = this.emptyForm(); }
}
