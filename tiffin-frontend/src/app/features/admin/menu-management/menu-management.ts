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
  isSaving = false;
  errorMessage = '';
  successMessage = '';
  selectedImage: File | null = null;
  showAddForm = false;
  brokenImages = new Set<number>();

  isEditMode = false;
  editingMenuItemId: number | null = null;

  newMenuItem = this.createEmptyMenuItem();

  constructor(private menuService: MenuService, private cdr: ChangeDetectorRef) {}

  ngOnInit(): void {
    this.loadMenuItems();
  }

  private createEmptyMenuItem() {
    return {
      name: '',
      description: '',
      price: 0,
      category: '',
      imageUrl: '',
      isAvailable: true,
      isActive: true
    };
  }

  loadMenuItems(): void {
    this.isLoading = true;
    this.errorMessage = '';

    this.menuService.getAdminMenuItems().subscribe({
      next: (response) => {
        this.menuItems = response;
        this.brokenImages.clear();
        this.isLoading = false;
        this.cdr.detectChanges();
      },
      error: (error) => {
        console.error('Unable to load menu items:', error);
        this.errorMessage = error.error?.message || 'Unable to load menu items.';
        this.isLoading = false;
        this.cdr.detectChanges();
      }
    });
  }

  openAddForm(): void {
    this.resetForm();
    this.errorMessage = '';
    this.successMessage = '';
    this.showAddForm = true;
  }

  closeAddForm(): void {
    this.showAddForm = false;
    this.resetForm();
  }

  private resetForm(): void {
    this.newMenuItem = this.createEmptyMenuItem();
    this.selectedImage = null;
    this.isEditMode = false;
    this.editingMenuItemId = null;
    this.isSaving = false;
  }

  saveMenuItem(): void {
    this.errorMessage = '';
    this.successMessage = '';

    if (!this.newMenuItem.name.trim()) {
      this.errorMessage = 'Menu item name is required.';
      return;
    }
    if (!this.newMenuItem.price || this.newMenuItem.price <= 0) {
      this.errorMessage = 'Price must be greater than zero.';
      return;
    }
    if (!this.newMenuItem.category) {
      this.errorMessage = 'Please select a category.';
      return;
    }

    this.isSaving = true;

    if (this.selectedImage) {
      this.menuService.uploadImage(this.selectedImage).subscribe({
        next: (response) => {
          this.newMenuItem.imageUrl = response.imageUrl;
          this.saveMenuItemData();
        },
        error: (error) => {
          console.error('Image upload failed:', error);
          this.errorMessage = error.error?.message || 'Unable to upload image.';
          this.isSaving = false;
          this.cdr.detectChanges();
        }
      });
    } else {
      this.saveMenuItemData();
    }
  }

  saveMenuItemData(): void {
    const request = this.isEditMode && this.editingMenuItemId !== null
      ? this.menuService.updateMenuItem(this.editingMenuItemId, this.newMenuItem)
      : this.menuService.addMenuItem(this.newMenuItem);

    const wasEdit = this.isEditMode;

    request.subscribe({
      next: () => {
        this.closeAddForm();
        this.successMessage = wasEdit
          ? 'Menu item updated successfully.'
          : 'Menu item added successfully.';
        this.loadMenuItems();
      },
      error: (error) => {
        console.error('Error saving menu item:', error);
        this.errorMessage = error.error?.message || 'Unable to save menu item.';
        this.isSaving = false;
        this.cdr.detectChanges();
      }
    });
  }

  onImageSelected(event: Event): void {
    const input = event.target as HTMLInputElement;
    if (input.files && input.files.length > 0) {
      this.selectedImage = input.files[0];
    }
  }

  onImageError(itemId: number): void {
    this.brokenImages.add(itemId);
  }

  editMenuItem(item: MenuItem): void {
    this.errorMessage = '';
    this.successMessage = '';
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
      'Are you sure you want to deactivate this menu item?'
    );

    if (!confirmed) {
      return;
    }

    this.errorMessage = '';
    this.successMessage = '';

    this.menuService.deleteMenuItem(id).subscribe({
      next: (res) => {
        this.successMessage = res?.message || 'Menu item deactivated successfully.';
        this.loadMenuItems();
      },
      error: (error) => {
        console.error('Error deleting menu item:', error);
        this.errorMessage = error.error?.message || 'Unable to delete menu item.';
        this.cdr.detectChanges();
      }
    });
  }
}