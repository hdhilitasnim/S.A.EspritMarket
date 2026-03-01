export interface Commission {
    id?: number;
    rate: number;
    amount: number;
    storeId: number;
    financialReportIds?: number[];
}

export interface CommissionCreateUpdateDTO {
    rate: number;
    amount: number;
    storeId: number;
}
