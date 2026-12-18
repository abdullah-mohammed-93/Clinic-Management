import { Component, OnInit } from '@angular/core';
import { ClinicApiService } from '../../services/clinic-api.service';

@Component({ selector: 'app-departments', templateUrl: './departments.component.html', styleUrls: ['./departments.component.css'] })
export class DepartmentsComponent implements OnInit {
  items: any[] = []; name = ''; description = ''; editingId: number | null = null; error = '';
  readonly suggestedDepartments = [
    { name: 'Cardiology', description: 'Heart and cardiovascular care' },
    { name: 'Pediatrics', description: 'Healthcare for children' },
    { name: 'Orthopedics', description: 'Bones, joints and muscles' },
    { name: 'Dermatology', description: 'Skin, hair and nails' },
    { name: 'Neurology', description: 'Brain and nervous system' },
    { name: 'Internal Medicine', description: 'Adult general medical care' },
    { name: 'Dentistry', description: 'Dental and oral healthcare' },
    { name: 'Ophthalmology', description: 'Eye care' }
  ];
  constructor(private api: ClinicApiService) {}
  ngOnInit(): void { this.load(); }
  load(): void { this.api.getAll('departments').subscribe({ next: x => this.items = x, error: () => this.error = 'Could not load departments.' }); }
  addSuggested(item: { name: string; description: string }): void {
    if (this.items.some(x => (x.name || '').toLowerCase() === item.name.toLowerCase())) {
      this.error = `${item.name} already exists.`;
      return;
    }
    this.error = '';
    this.api.create('departments', item).subscribe({
      next: () => this.load(),
      error: () => this.error = `Could not add ${item.name}. Please try again.`
    });
  }
  isDepartmentAdded(name: string): boolean {
    return this.items.some(x => (x.name || '').toLowerCase() === name.toLowerCase());
  }
  save(): void {
    this.error = ''; const data = { name: this.name, description: this.description };
    const request = this.editingId ? this.api.update('departments', this.editingId, data) : this.api.create('departments', data);
    request.subscribe({ next: () => { this.reset(); this.load(); }, error: () => this.error = 'Could not save department. Check that the name is unique.' });
  }
  edit(item: any): void { this.editingId = item.id; this.name = item.name; this.description = item.description || ''; }
  remove(id: number): void { if (confirm('Delete this department?')) this.api.delete('departments', id).subscribe({ next: () => this.load(), error: () => this.error = 'Cannot delete this department while it is used by doctors.' }); }
  reset(): void { this.editingId = null; this.name = ''; this.description = ''; }
}
