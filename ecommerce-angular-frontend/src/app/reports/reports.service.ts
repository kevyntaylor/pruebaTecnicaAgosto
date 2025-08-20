import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { environment } from '../../environments/environment';
import { Product } from '../products/products.service';

export interface Reports {
  activeProducts: Product[];
  topProducts: string[];
  topCustomers: string[];
}

@Injectable({ providedIn: 'root' })
export class ReportsService {
  constructor(private http: HttpClient) {}
  get() { return this.http.get<Reports>(`${environment.api}/reports`); }
}
