import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { API_BASE_URL } from './api.config';

export interface MenuItem {
  id: number;
  name: string;
  description: string;
  imageUrl: string;
  category: string;
  price: number;
  isAvailable: boolean;
  isActive: boolean;
}

@Injectable({
  providedIn: 'root'
})
export class MenuService {

  private readonly menuUrl = `${API_BASE_URL}/menu`;

  constructor(private http: HttpClient) {}

  getMenuItems(): Observable<MenuItem[]> {
    return this.http.get<MenuItem[]>(this.menuUrl);
  }
}