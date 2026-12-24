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

export interface ImageUploadResponse {
  imageUrl: string;
}

@Injectable({
  providedIn: 'root'
})
export class MenuService {

  private readonly menuUrl = `${API_BASE_URL}/menu`;

  constructor(private http: HttpClient) {}

  getMenuItems(category?: string): Observable<MenuItem[]> {
    const url = category ? `${this.menuUrl}?category=${encodeURIComponent(category)}` : this.menuUrl;
    return this.http.get<MenuItem[]>(url);
  }

  getAdminMenuItems(): Observable<MenuItem[]> {
    return this.http.get<MenuItem[]>(`${this.menuUrl}/admin`);
  }

  addMenuItem(menuItem: Partial<MenuItem>): Observable<MenuItem> {
    return this.http.post<MenuItem>(this.menuUrl, menuItem);
  }

  uploadImage(file: File): Observable<ImageUploadResponse> {
    const formData = new FormData();
    formData.append('file', file);

    return this.http.post<ImageUploadResponse>(
      `${this.menuUrl}/upload-image`,
      formData
    );
  }

  updateMenuItem(
    id: number,
    menuItem: Partial<MenuItem>
  ): Observable<MenuItem> {
    return this.http.put<MenuItem>(
      `${this.menuUrl}/${id}`,
      menuItem
    );
  }

  deleteMenuItem(id: number): Observable<{ message: string }> {
    return this.http.delete<{ message: string }>(`${this.menuUrl}/${id}`);
  }
}