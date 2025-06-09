package DTO;

import DomainLayer.Shift.ShiftBL;

import java.util.Date;

public record potentialWorkersDTO( String WorkerId,
                                   Date ShiftDate,
                                   String ShiftBranch,
                                   ShiftBL.shiftType whichShift) {
}
