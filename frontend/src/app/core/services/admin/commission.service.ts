import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { Commission, CommissionCreateUpdateDTO } from '../../models/admin/commission.model';

@Injectable({
    providedIn: 'root'
})
export class CommissionService {
    private apiUrl = 'http://localhost:8081/api/admin/commissions';

    constructor(private http: HttpClient) { }

    getAllCommissions(): Observable<Commission[]> {
        return this.http.get<Commission[]>(this.apiUrl);
    }

    getCommissionById(id: number): Observable<Commission> {
        return this.http.get<Commission>(`${this.apiUrl}/${id}`);
    }

    createCommission(commissionDto: CommissionCreateUpdateDTO): Observable<Commission> {
        return this.http.post<Commission>(this.apiUrl, commissionDto);
    }

    updateCommission(id: number, commissionDto: CommissionCreateUpdateDTO): Observable<Commission> {
        return this.http.put<Commission>(`${this.apiUrl}/${id}`, commissionDto);
    }

    deleteCommission(id: number): Observable<void> {
        return this.http.delete<void>(`${this.apiUrl}/${id}`);
    }
}
