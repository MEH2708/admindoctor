import { Component, OnInit } from '@angular/core';
import { ActivatedRoute } from '@angular/router';
import { MatDialog } from '@angular/material/dialog';
import { SlotService } from '../../../services/slot.service';
import { Slot } from '../../../models/slot.model';
import { CreateSlotDialogComponent } from '../create-slot-dialog/create-slot-dialog.component';
import { RescheduleSlotDialogComponent } from '../reschedule-slot-dialog/reschedule-slot-dialog.component';

@Component({
  selector: 'app-slot-management',
  templateUrl: './slot-management.component.html'
})
export class SlotManagementComponent implements OnInit {
  slots: Slot[] = [];
  doctorId!: string;

  constructor(
    private route: ActivatedRoute,
    private slotService: SlotService,
    private dialog: MatDialog
  ) {}

  ngOnInit(): void {
    this.doctorId = this.route.snapshot.paramMap.get('doctorId')!;
    this.loadSlots();
  }

  loadSlots(): void {
    this.slotService.getSlotsByDoctor(this.doctorId).subscribe({
      next: data => (this.slots = data),
      error: err => console.error(err)
    });
  }

  openCreateSlot(): void {
    this.dialog.open(CreateSlotDialogComponent, {
      width: '400px',
      data: { doctorId: this.doctorId }
    }).afterClosed().subscribe(ok => {
      if (ok) this.loadSlots();
    });
  }

  openReschedule(slotId: string): void {
    this.dialog.open(RescheduleSlotDialogComponent, {
      width: '400px',
      data: { slotId }
    }).afterClosed().subscribe(ok => {
      if (ok) this.loadSlots();
    });
  }

  book(slotId: string): void {
    this.slotService.bookSlot(slotId).subscribe({
      next: () => this.loadSlots(),
      error: err => console.error(err)
    });
  }

  cancel(slotId: string): void {
    this.slotService.cancelSlot(slotId).subscribe({
      next: () => this.loadSlots(),
      error: err => console.error(err)
    });
  }
}


