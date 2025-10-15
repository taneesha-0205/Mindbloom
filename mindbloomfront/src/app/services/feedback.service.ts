import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { Feedback } from '../models/feedback';
import url from './serverurl';

@Injectable({
  providedIn: 'root'
})
export class FeedbackService {

  constructor(private http: HttpClient) { }

  getAllFeedbacks(): Observable<Feedback[]> {
    return this.http.get<Feedback[]>(url + "/feedback");
  }

  addFeedback(fd: Feedback): Observable<Feedback> {
    return this.http.post<Feedback>(url + "/feedback", fd);
  }

  del(id: any): Observable<any> {
    return this.http.delete(url + "/feedback/" + id);
  }

  update(id: any, fd: Feedback): Observable<Feedback> {
    return this.http.put<Feedback>(url + "/feedback/" + id, fd);
  }

  search(id: any): Observable<Feedback> {
    return this.http.get<Feedback>(url + "/feedback/" + id);
  }

  login(em: any,ps:any): Observable<Feedback> {
    return this.http.get<Feedback>(url + "/adminlogin/" +em+ "/" +ps);
  }
}
