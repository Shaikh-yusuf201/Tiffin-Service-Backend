import { Component, OnInit, ChangeDetectorRef  } from '@angular/core';
import { CommonModule } from '@angular/common';
import { MenuService, MenuItem } from '../../../core/services/menu';
import { FormsModule } from '@angular/forms';

@Component({
  selector: 'app-menu-management',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './menu-management.html',
  styleUrl: './menu-management.css'
})
export class MenuManagement implements OnInit {

  menuItems: MenuItem[] = [];
  isLoading = false;
  errorMessage = '';
  selectedImage: File | null = null;
  showAddForm = false;

  isEditMode = false;
editingMenuItemId: number | null = null;

newMenuItem = {
  name: '',
  description: '',
  price: 0,
  category: '',
  imageUrl: '',
  isAvailable: true,
  isActive: true
};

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

openAddForm(): void {
  this.showAddForm = true;
}

closeAddForm(): void {
  this.showAddForm = false;
}

saveMenuItem(): void {

  if (this.selectedImage) {

    this.menuService.uploadImage(this.selectedImage).subscribe({

      next: (response) => {
        this.newMenuItem.imageUrl = response.imageUrl;
        this.saveMenuItemData();
      },

      error: (error) => {
        console.error('Image upload failed:', error);
        this.errorMessage = 'Unable to upload image.';
      }

    });

  } else {
    this.saveMenuItemData();
  }
}


saveMenuItemData(): void {

  const request = this.isEditMode && this.editingMenuItemId !== null
    ? this.menuService.updateMenuItem(
        this.editingMenuItemId,
        this.newMenuItem
      )
    : this.menuService.addMenuItem(this.newMenuItem);

  request.subscribe({

    next: (response) => {
      console.log('Menu item saved:', response);

      this.closeAddForm();

      this.newMenuItem = {
        name: '',
        description: '',
        price: 0,
        category: '',
        imageUrl: '',
        isAvailable: true,
        isActive: true
      };

      this.selectedImage = null;
      this.isEditMode = false;
      this.editingMenuItemId = null;

      this.loadMenuItems();
    },

    error: (error) => {
      console.error('Error saving menu item:', error);
      this.errorMessage = 'Unable to save menu item.';
    }

  });
}

onImageSelected(event: Event): void {
  const input = event.target as HTMLInputElement;

  if (input.files && input.files.length > 0) {
    this.selectedImage = input.files[0];
  }
}

editMenuItem(item: MenuItem): void {

  this.isEditMode = true;
  this.editingMenuItemId = item.id;

  this.newMenuItem = {
    name: item.name,
    description: item.description,
    price: item.price,
    category: item.category,
    imageUrl: item.imageUrl,
    isAvailable: item.isAvailable,
    isActive: item.isActive
  };

  this.selectedImage = null;
  this.showAddForm = true;
}

deleteMenuItem(id: number): void {

  const confirmed = confirm(
    'Are you sure you want to delete this menu item?'
  );

  if (!confirmed) {
    return;
  }

  this.menuService.deleteMenuItem(id).subscribe({

    next: () => {
      console.log('Menu item deleted successfully');
      this.loadMenuItems();
    },

    error: (error) => {
      console.error('Error deleting menu item:', error);
      this.errorMessage = 'Unable to delete menu item.';
    }

  });
}
}