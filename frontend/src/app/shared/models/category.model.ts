export interface Category {
    id?: number;
    name: string;
    description: string;
    type: CategoryType;
}

export enum CategoryType {
    DIGITAL = 'DIGITAL',
    PHYSICAL = 'PHYSICAL',
    SERVICE = 'SERVICE',
    EDUCATION = 'EDUCATION',
    ART = 'ART',
    TECH = 'TECH'
}
