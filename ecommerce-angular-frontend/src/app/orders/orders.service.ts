import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { environment } from '../../environments/environment';

export interface OrderItem { productId: string; qty: number; unitPrice: number; }
export interface Order {
  id?: string; userId?: string; items: OrderItem[];
  subtotal?: number; total?: number; randomOrder?: boolean; createdAt?: string; status?: string;
}

@Injectable({ providedIn: 'root' })
export class OrdersService {
  private base = `${environment.api}/orders`;
  constructor(private http: HttpClient) {}
  list() { return this.http.get<Order[]>(this.base); }
  create(order: Order) { return this.http.post<Order>(this.base, order); }
  createRandom(n: number) { return this.http.post<Order>(`${this.base}/random`, {}, { params: { n } }); }
}
