import { Component, OnInit, ChangeDetectorRef  } from '@angular/core';
import { CommonModule } from '@angular/common';
import { MenuService, MenuItem } from '../../../core/services/menu';

@Component({
  selector: 'app-menu-management',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './menu-management.html',
  styleUrl: './menu-management.css'
})
export class MenuManagement implements OnInit {

  menuItems: MenuItem[] = [];
  isLoading = false;
  errorMessage = '';

  constructor(private menuService: MenuService ,   private cdr: ChangeDetectorRef) {}

  ngOnInit(): void {
    this.loadMenuItems();
  }


loadMenuItems(): void {
  this.isLoading = true;
  this.errorMessage = '';

  console.log('Loading menu items started');

  this.menuService.getMenuItems().subscribe({
    next: (response) => {
      console.log('Menu API response:', response);

      this.menuItems = response;
      this.isLoading = false;
      this.cdr.detectChanges();

      console.log('Loading completed:', this.isLoading);
    },
    error: (error) => {
      console.error('Unable to load menu items:', error);

      this.errorMessage = 'Unable to load menu items.';
      this.isLoading = false;
      this.cdr.detectChanges();
    }
  });
}
}