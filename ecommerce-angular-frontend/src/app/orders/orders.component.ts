import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { OrdersService, Order } from './orders.service';

@Component({
  standalone: true,
  selector: 'app-orders',
  imports: [CommonModule, FormsModule],
  templateUrl: './orders.component.html',
  styleUrls: ['./orders.component.css']
})
export class OrdersComponent implements OnInit {
  data: Order[] = [];
  constructor(private api: OrdersService) {}
  ngOnInit() { this.reload(); }
  reload() { this.api.list().subscribe(d => this.data = d); }
  random() { this.api.createRandom(3).subscribe(o => { alert('Orden creada. Total: ' + o.total); this.reload(); }); }
}
