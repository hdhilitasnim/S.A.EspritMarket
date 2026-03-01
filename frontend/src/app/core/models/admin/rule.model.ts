import { RuleCategory } from './rule-category.enum';

export interface Rule {
    id?: number;
    title: string;
    text?: string;
    category: RuleCategory;
    active: boolean;
    mandatory: boolean;
    createdAt?: string;
    updatedAt?: string;
    createdById?: number;
    appliesToStoreIds?: number[];
}

export interface RuleCreateUpdateDTO {
    title: string;
    text?: string;
    category: RuleCategory;
    active: boolean;
    mandatory: boolean;
    storeIds?: number[];
}
