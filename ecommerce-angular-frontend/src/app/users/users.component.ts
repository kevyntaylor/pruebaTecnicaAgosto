import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { UsersService, User } from './users.service';

@Component({
  standalone: true,
  selector: 'app-users',
  imports: [CommonModule, FormsModule],
  templateUrl: './users.component.html',
  styleUrls: ['./users.component.css']
})
export class UsersComponent implements OnInit {
  data: User[] = [];
  form: User | null = null;
  constructor(private api: UsersService) {}
  ngOnInit() { this.reload(); }
  reload() { this.api.list().subscribe(d => this.data = d); }
  new() { this.form = { role: 'USER', completedOrders: 0 }; }
  edit(u: User) { this.form = { ...u }; }
  cancel() { this.form = null; }
  save() {
    if (!this.form) return;
    const call = this.form.id ? this.api.update(this.form.id!, this.form) : this.api.create(this.form);
    call.subscribe(() => { this.form = null; this.reload(); });
  }
  del(u: User) {
    if (!u.id) return;
    if (!confirm('Eliminar usuario?')) return;
    this.api.remove(u.id).subscribe(() => this.reload());
  }
}
