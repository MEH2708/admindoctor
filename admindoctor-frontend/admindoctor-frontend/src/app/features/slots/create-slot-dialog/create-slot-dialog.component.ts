import { Component, Inject } from '@angular/core';
import { MAT_DIALOG_DATA, MatDialogRef } from '@angular/material/dialog';
import { SlotService } from '../../../services/slot.service';

@Component({
  templateUrl: './create-slot-dialog.component.html'
})
export class CreateSlotDialogComponent {
  adminId = 'ADMIN_001'; // static as discussed
  date = '';
  startTime = '';
  endTime = '';

  constructor(
    private slotService: SlotService,
    private dialogRef: MatDialogRef<CreateSlotDialogComponent>,
    @Inject(MAT_DIALOG_DATA) public data: { doctorId: string }
  ) {}

  save(): void {
    if (!this.date || !this.startTime || !this.endTime) return;

    this.slotService.createSlot(
      this.adminId,
      this.data.doctorId,
      this.date,
      this.startTime,
      this.endTime
    ).subscribe({
      next: () => this.dialogRef.close(true),
      error: err => console.error(err)
    });
  }
}


