import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { Rule, RuleCreateUpdateDTO } from '../../models/admin/rule.model';

@Injectable({
    providedIn: 'root'
})
export class RuleService {
    private apiUrl = 'http://localhost:8081/api/admin/rules';

    constructor(private http: HttpClient) { }

    getAllRules(): Observable<Rule[]> {
        return this.http.get<Rule[]>(this.apiUrl);
    }

    getRuleById(id: number): Observable<Rule> {
        return this.http.get<Rule>(`${this.apiUrl}/${id}`);
    }

    createRule(ruleDto: RuleCreateUpdateDTO): Observable<Rule> {
        return this.http.post<Rule>(this.apiUrl, ruleDto);
    }

    updateRule(id: number, ruleDto: RuleCreateUpdateDTO): Observable<Rule> {
        return this.http.put<Rule>(`${this.apiUrl}/${id}`, ruleDto);
    }

    deleteRule(id: number): Observable<void> {
        return this.http.delete<void>(`${this.apiUrl}/${id}`);
    }
}
