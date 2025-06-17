package DTO;

import DomainLayer.Shift.ShiftBL;

import java.util.Date;

public record ShiftRoleDTO( String Role,
                            Date ShiftDate,
                            String ShiftBranch,

                            ShiftBL.shiftType whichShift,
                            Integer howMuch ) {
}
