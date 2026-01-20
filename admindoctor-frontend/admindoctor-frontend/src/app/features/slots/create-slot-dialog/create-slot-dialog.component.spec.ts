import { ComponentFixture, TestBed } from '@angular/core/testing';

import { CreateSlotDialogComponent } from './create-slot-dialog.component';

describe('CreateSlotDialogComponent', () => {
  let component: CreateSlotDialogComponent;
  let fixture: ComponentFixture<CreateSlotDialogComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [CreateSlotDialogComponent]
    })
    .compileComponents();
    
    fixture = TestBed.createComponent(CreateSlotDialogComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
