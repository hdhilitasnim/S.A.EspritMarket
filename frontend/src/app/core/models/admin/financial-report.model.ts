export interface FinancialReport {
    id?: number;
    revenue: number;
    commissionAmount: number;
    net: number;
    date: string;
    generatedAt?: string;
    commissionId?: number;
}

export interface FinancialReportCreateUpdateDTO {
    revenue: number;
    commissionAmount: number;
    net: number;
    date: string;
    commissionId?: number;
}
