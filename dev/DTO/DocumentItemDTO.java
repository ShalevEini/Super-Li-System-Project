package DTO;

import DomainLayer.Shift.ShiftBL;

import java.time.LocalDateTime;

public record DocumentItemDTO( String driverName,
                               String truck,
                               LocalDateTime dateTime,
                               ShiftBL.shiftType whichShift,
                               String item,
                               int quantity,
 String branch) {
}

