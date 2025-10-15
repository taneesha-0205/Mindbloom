import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { Mood } from '../models/mood';
import url from './serverurl';

@Injectable({
  providedIn: 'root'
})
export class MoodService {

  constructor(private http: HttpClient) { }

  getAllEmps(): Observable<Mood[]> {
    return this.http.get<Mood[]>(url + "/mood");
  }

  addEmp(md: Mood): Observable<Mood> {
    return this.http.post<Mood>(url + "/mood", md);
  }

  del(id: any): Observable<any> {
    return this.http.delete(url + "/mood/" + id);
  }

  update(id: any, md: Mood): Observable<Mood> {
    return this.http.put<Mood>(url + "/mood/" + id, md);
  }

  search(id: any): Observable<Mood> {
    return this.http.get<Mood>(url + "/mood/" + id);
  }

  login(em: any, ps: any): Observable<Mood> {
    return this.http.get<Mood>(url + "/mood/" + em + "/" + ps);
  }
}
