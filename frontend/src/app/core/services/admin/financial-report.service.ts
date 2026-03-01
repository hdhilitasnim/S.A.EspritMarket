import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { FinancialReport, FinancialReportCreateUpdateDTO } from '../../models/admin/financial-report.model';

@Injectable({
    providedIn: 'root'
})
export class FinancialReportService {
    private apiUrl = 'http://localhost:8081/api/admin/financial-reports';

    constructor(private http: HttpClient) { }

    getAllFinancialReports(): Observable<FinancialReport[]> {
        return this.http.get<FinancialReport[]>(this.apiUrl);
    }

    getFinancialReportById(id: number): Observable<FinancialReport> {
        return this.http.get<FinancialReport>(`${this.apiUrl}/${id}`);
    }

    createFinancialReport(reportDto: FinancialReportCreateUpdateDTO): Observable<FinancialReport> {
        return this.http.post<FinancialReport>(this.apiUrl, reportDto);
    }

    updateFinancialReport(id: number, reportDto: FinancialReportCreateUpdateDTO): Observable<FinancialReport> {
        return this.http.put<FinancialReport>(`${this.apiUrl}/${id}`, reportDto);
    }

    deleteFinancialReport(id: number): Observable<void> {
        return this.http.delete<void>(`${this.apiUrl}/${id}`);
    }
}
