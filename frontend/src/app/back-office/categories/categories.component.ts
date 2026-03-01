import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormBuilder, FormGroup, ReactiveFormsModule, Validators } from '@angular/forms';
import { AdminCategoryService } from '../../core/services/admin/admin-category.service';
import { Category, CategoryType } from '../../shared/models/category.model';

@Component({
  selector: 'app-categories',
  standalone: true,
  imports: [CommonModule, ReactiveFormsModule],
  templateUrl: './categories.component.html',
  styleUrls: ['./categories.component.css']
})
export class CategoriesComponent implements OnInit {
  categories: Category[] = [];
  filteredCategories: Category[] = [];
  categoryTypes = Object.values(CategoryType);
  searchTerm = '';

  categoryForm: FormGroup;
  isModalOpen = false;
  isEditing = false;
  currentCategoryId: number | null = null;

  // Icon map for category types
  typeIcons: Record<string, string> = {
    DIGITAL: 'fas fa-laptop-code',
    PHYSICAL: 'fas fa-box',
    SERVICE: 'fas fa-briefcase',
    EDUCATION: 'fas fa-graduation-cap',
    ART: 'fas fa-palette',
    TECH: 'fas fa-microchip'
  };

  constructor(
    private categoryService: AdminCategoryService,
    private fb: FormBuilder
  ) {
    this.categoryForm = this.fb.group({
      name: ['', Validators.required],
      description: [''],
      type: [CategoryType.DIGITAL, Validators.required]
    });
  }

  ngOnInit(): void {
    this.loadCategories();
  }

  loadCategories(): void {
    this.categoryService.getAllCategories().subscribe({
      next: (data) => {
        this.categories = data;
        this.filteredCategories = data;
      },
      error: (err) => console.error('Error fetching categories', err)
    });
  }

  getTypeIcon(type: string): string {
    return this.typeIcons[type] || 'fas fa-tag';
  }

  filterCategories(event: Event): void {
    const term = (event.target as HTMLInputElement).value.toLowerCase();
    this.searchTerm = term;
    this.filteredCategories = this.categories.filter(c =>
      c.name.toLowerCase().includes(term) ||
      (c.description && c.description.toLowerCase().includes(term))
    );
  }

  openModal(category?: Category): void {
    this.isModalOpen = true;
    if (category) {
      this.isEditing = true;
      this.currentCategoryId = category.id!;
      this.categoryForm.patchValue({
        name: category.name,
        description: category.description,
        type: category.type
      });
    } else {
      this.isEditing = false;
      this.currentCategoryId = null;
      this.categoryForm.reset({ type: CategoryType.DIGITAL });
    }
  }

  closeModal(): void {
    this.isModalOpen = false;
    this.categoryForm.reset();
  }

  onSubmit(): void {
    if (this.categoryForm.invalid) return;

    const categoryData: Category = this.categoryForm.value;

    if (this.isEditing && this.currentCategoryId) {
      this.categoryService.updateCategory(this.currentCategoryId, categoryData).subscribe({
        next: () => {
          this.loadCategories();
          this.closeModal();
        },
        error: (err) => console.error('Error updating category', err)
      });
    } else {
      this.categoryService.createCategory(categoryData).subscribe({
        next: () => {
          this.loadCategories();
          this.closeModal();
        },
        error: (err) => console.error('Error creating category', err)
      });
    }
  }

  deleteCategory(id: number): void {
    if (confirm('Are you sure you want to delete this category?')) {
      this.categoryService.deleteCategory(id).subscribe({
        next: () => this.loadCategories(),
        error: (err) => console.error('Error deleting category', err)
      });
    }
  }
}
