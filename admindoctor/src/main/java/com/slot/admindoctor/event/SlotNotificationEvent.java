package com.slot.admindoctor.event;

import java.io.Serializable;

public class SlotNotificationEvent implements Serializable {

    private static final long serialVersionUID = 1L;

    private String slotId;
    private String doctorId;
    private String adminId;
    private String action;

    // ✅ REQUIRED: No-arg constructor (for Jackson)
    public SlotNotificationEvent() {
    }

    // ✅ REQUIRED: Constructor used in SlotService
    public SlotNotificationEvent(
            String slotId,
            String doctorId,
            String adminId,
            String action) {

        this.slotId = slotId;
        this.doctorId = doctorId;
        this.adminId = adminId;
        this.action = action;
    }

    // ✅ GETTERS (used by listener)
    public String getSlotId() {
        return slotId;
    }

    public String getDoctorId() {
        return doctorId;
    }

    public String getAdminId() {
        return adminId;
    }

    public String getAction() {
        return action;
    }

    // ✅ SETTERS (used by Jackson)
    public void setSlotId(String slotId) {
        this.slotId = slotId;
    }

    public void setDoctorId(String doctorId) {
        this.doctorId = doctorId;
    }

    public void setAdminId(String adminId) {
        this.adminId = adminId;
    }

    public void setAction(String action) {
        this.action = action;
    }
}
