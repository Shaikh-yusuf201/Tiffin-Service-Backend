import { Component, OnInit, ChangeDetectorRef } from '@angular/core';
import { CommonModule } from '@angular/common';
import { MenuService, MenuItem } from '../../../../core/services/menu';

@Component({
  selector: 'app-customer-menu',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './Customer-Menu.html',
  styleUrl: './Customer-Menu.css'
})
export class CustomerMenuComponent implements OnInit {

  menuItems: MenuItem[] = [];

  isLoading = false;
  errorMessage = '';

  constructor(
    private menuService: MenuService,
    private cdr: ChangeDetectorRef
  ) {}

  ngOnInit(): void {
    this.loadMenuItems();
  }

  loadMenuItems(): void {

    this.isLoading = true;
    this.errorMessage = '';

    this.menuService.getMenuItems().subscribe({

      next: (response) => {

        this.menuItems = response.filter(
          item => item.isActive && item.isAvailable
        );

        this.isLoading = false;
        this.cdr.detectChanges();
      },

      error: (error) => {

        console.error('Error loading customer menu:', error);

        this.errorMessage = 'Unable to load menu items.';
        this.isLoading = false;

        this.cdr.detectChanges();
      }

    });
  }
}