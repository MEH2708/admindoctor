import { Component, Inject } from '@angular/core';
import { MatDialogRef, MAT_DIALOG_DATA } from '@angular/material/dialog';
import { SlotService } from '../../../services/slot.service';

@Component({
  selector: 'app-reschedule-slot-dialog',
  templateUrl: './reschedule-slot-dialog.component.html'
})
export class RescheduleSlotDialogComponent {

  newDate!: string;
  newStartTime!: string;
  newEndTime!: string;

  constructor(
    private slotService: SlotService,
    private dialogRef: MatDialogRef<RescheduleSlotDialogComponent>,
    @Inject(MAT_DIALOG_DATA) public data: { slotId: string }
  ) {}

  save(): void {
    if (!this.newDate || !this.newStartTime || !this.newEndTime) {
      return;
    }

    // 🔴 IMPORTANT FIX: Spring LocalTime needs seconds
    const startTime =
      this.newStartTime.length === 5
        ? `${this.newStartTime}:00`
        : this.newStartTime;

    const endTime =
      this.newEndTime.length === 5
        ? `${this.newEndTime}:00`
        : this.newEndTime;

    this.slotService
      .rescheduleSlot(
        this.data.slotId,
        this.newDate,
        startTime,
        endTime
      )
      .subscribe({
        next: () => this.dialogRef.close(true),
        error: err => console.error('Reschedule failed', err)
      });
  }

  cancel(): void {
    this.dialogRef.close(false);
  }
}



