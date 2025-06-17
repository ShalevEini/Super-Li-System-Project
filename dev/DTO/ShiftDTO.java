package DTO;

import DomainLayer.Shift.ShiftBL;

import java.util.Date;

public record ShiftDTO(Date ShiftDate, String ShiftBranch, ShiftBL.shiftType whichShift,double HowMuchTimeTheShift) {
}
