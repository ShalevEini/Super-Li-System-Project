package DTO;

import DomainLayer.Shift.ShiftBL;

import java.util.Date;

public record ShiftWorkerDTO( String WorkerId,
                              Date ShiftDate,
                              String ShiftBranch,
                              String Role,
                              ShiftBL.shiftType whichShift) {
}
