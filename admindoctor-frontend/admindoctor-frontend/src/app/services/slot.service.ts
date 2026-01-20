import { HttpClient, HttpParams } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { Slot } from '../models/slot.model';

@Injectable({ providedIn: 'root' })
export class SlotService {
  private baseUrl = 'http://13.204.238.232:8080/api/slots';

  constructor(private http: HttpClient) {}

  getSlotsByDoctor(doctorId: string): Observable<Slot[]> {
    return this.http.get<Slot[]>(`${this.baseUrl}/doctor/${doctorId}`);
  }

  createSlot(
    adminId: string,
    doctorId: string,
    date: string,
    startTime: string,
    endTime: string
  ): Observable<Slot> {
    const params = new HttpParams()
      .set('adminId', adminId)
      .set('doctorId', doctorId)
      .set('date', date)
      .set('startTime', startTime)
      .set('endTime', endTime);

    return this.http.post<Slot>(`${this.baseUrl}/create`, null, { params });
  }

  bookSlot(slotId: string): Observable<Slot> {
    return this.http.put<Slot>(`${this.baseUrl}/book/${slotId}`, {});
  }

  cancelSlot(slotId: string): Observable<Slot> {
    return this.http.put<Slot>(`${this.baseUrl}/cancel/${slotId}`, {});
  }

  rescheduleSlot(
    slotId: string,
    newDate: string,
    newStartTime: string,
    newEndTime: string
  ): Observable<Slot> {
    const params = new HttpParams()
      .set('newDate', newDate)
      .set('newStartTime', newStartTime)
      .set('newEndTime', newEndTime);

    return this.http.put<Slot>(
      `${this.baseUrl}/reschedule/${slotId}`,
      null,
      { params }
    );
  }
}
