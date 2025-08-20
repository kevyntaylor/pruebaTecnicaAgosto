import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { environment } from '../../environments/environment';

export interface User { id?: string; email?: string; role?: string; completedOrders?: number; passwordHash?: string; }

@Injectable({ providedIn: 'root' })
export class UsersService {
  private base = `${environment.api}/users`;
  constructor(private http: HttpClient) {}
  list() { return this.http.get<User[]>(this.base); }
  create(u: User) { return this.http.post<User>(this.base, u); }
  update(id: string, u: User) { return this.http.put<User>(`${this.base}/${id}`, u); }
  remove(id: string) { return this.http.delete<void>(`${this.base}/${id}`); }
  me() { return this.http.get<User>(`${this.base}/me`); }
}
