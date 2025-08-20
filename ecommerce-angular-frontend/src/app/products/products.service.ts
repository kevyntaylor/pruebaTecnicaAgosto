import { Injectable } from '@angular/core';
import { HttpClient, HttpParams } from '@angular/common/http';
import { environment } from '../../environments/environment';

export interface Product {
  id?: string;
  sku?: string;
  name?: string;
  category?: string;
  active?: boolean;
  price?: number;
  stock?: number;
}

@Injectable({ providedIn: 'root' })
export class ProductsService {
  private base = `${environment.api}/products`;
  constructor(private http: HttpClient) {}
  list() { return this.http.get<Product[]>(this.base); }
  create(p: Product) { return this.http.post<Product>(this.base, p); }
  update(id: string, p: Product) { return this.http.put<Product>(`${this.base}/${id}`, p); }
  remove(id: string) { return this.http.delete<void>(`${this.base}/${id}`); }
  search(params: any) {
    let hp = new HttpParams();
    Object.keys(params).forEach(k => { if (params[k] !== null && params[k] !== undefined && params[k] !== '') hp = hp.set(k, params[k]); });
    return this.http.get<Product[]>(`${this.base}/search`, { params: hp });
  }
}
