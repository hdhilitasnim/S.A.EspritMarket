import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormBuilder, FormGroup, ReactiveFormsModule, Validators } from '@angular/forms';
import { RuleService } from '../../core/services/admin/rule.service';
import { Rule, RuleCreateUpdateDTO } from '../../core/models/admin/rule.model';
import { RuleCategory } from '../../core/models/admin/rule-category.enum';

@Component({
  selector: 'app-rules',
  standalone: true,
  imports: [CommonModule, ReactiveFormsModule],
  templateUrl: './rules.component.html',
  styleUrls: ['./rules.component.css']
})
export class RulesComponent implements OnInit {
  rules: Rule[] = [];
  categories = Object.values(RuleCategory);

  ruleForm: FormGroup;
  isModalOpen = false;
  isEditing = false;
  currentRuleId: number | null = null;

  constructor(
    private ruleService: RuleService,
    private fb: FormBuilder
  ) {
    this.ruleForm = this.fb.group({
      title: ['', Validators.required],
      text: [''],
      category: [RuleCategory.LEGAL_COMPLIANCE, Validators.required],
      active: [true],
      mandatory: [true]
    });
  }

  ngOnInit(): void {
    this.loadRules();
  }

  loadRules(): void {
    this.ruleService.getAllRules().subscribe({
      next: (data) => {
        this.rules = data;
      },
      error: (err) => console.error('Error fetching rules', err)
    });
  }

  openModal(rule?: Rule): void {
    this.isModalOpen = true;
    if (rule) {
      this.isEditing = true;
      this.currentRuleId = rule.id!;
      this.ruleForm.patchValue({
        title: rule.title,
        text: rule.text,
        category: rule.category,
        active: rule.active,
        mandatory: rule.mandatory
      });
    } else {
      this.isEditing = false;
      this.currentRuleId = null;
      this.ruleForm.reset({
        category: RuleCategory.LEGAL_COMPLIANCE,
        active: true,
        mandatory: true
      });
    }
  }

  closeModal(): void {
    this.isModalOpen = false;
    this.ruleForm.reset();
  }

  onSubmit(): void {
    if (this.ruleForm.invalid) return;

    const ruleData: RuleCreateUpdateDTO = this.ruleForm.value;

    if (this.isEditing && this.currentRuleId) {
      this.ruleService.updateRule(this.currentRuleId, ruleData).subscribe({
        next: () => {
          this.loadRules();
          this.closeModal();
        },
        error: (err) => console.error('Error updating rule', err)
      });
    } else {
      this.ruleService.createRule(ruleData).subscribe({
        next: () => {
          this.loadRules();
          this.closeModal();
        },
        error: (err) => console.error('Error creating rule', err)
      });
    }
  }

  deleteRule(id: number): void {
    if (confirm('Are you sure you want to delete this rule?')) {
      this.ruleService.deleteRule(id).subscribe({
        next: () => {
          this.loadRules();
        },
        error: (err) => console.error('Error deleting rule', err)
      });
    }
  }
}
