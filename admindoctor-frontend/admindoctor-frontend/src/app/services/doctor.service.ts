import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

@Injectable({ providedIn: 'root' })
export class DoctorService {

  private baseUrl = 'http://13.204.238.232:8080/api/doctors';

  constructor(private http: HttpClient) {}
  getDoctors() {
    return this.http.get<any[]>(this.baseUrl);
  }
}
