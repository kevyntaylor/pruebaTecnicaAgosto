import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { ProductsService, Product } from './products.service';

@Component({
  standalone: true,
  selector: 'app-products',
  imports: [CommonModule, FormsModule],
  templateUrl: './products.component.html',
  styleUrls: ['./products.component.css']
})
export class ProductsComponent implements OnInit {
  data: Product[] = [];
  form: Product | null = null;
  filters: any = { q:'', category:'', active: undefined, minPrice:'', maxPrice:'' };

  constructor(private api: ProductsService) {}
  ngOnInit() { this.reload(); }

  reload() { this.api.list().subscribe(d => this.data = d); }
  search() { this.api.search(this.filters).subscribe(d => this.data = d); }

  new() { this.form = { active: true, stock: 0, price: 0 }; }
  edit(p: Product) { this.form = { ...p }; }
  cancel() { this.form = null; }

  save() {
    if (!this.form) return;
    const call = this.form.id ? this.api.update(this.form.id!, this.form) : this.api.create(this.form);
    call.subscribe(() => { this.form = null; this.reload(); });
  }
  del(p: Product) {
    if (!p.id) return;
    if (!confirm('Eliminar producto?')) return;
    this.api.remove(p.id).subscribe(() => this.reload());
  }
}
