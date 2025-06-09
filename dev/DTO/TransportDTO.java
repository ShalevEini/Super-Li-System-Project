package DTO;

import DomainLayer.Shift.ShiftBL;

import java.time.LocalDateTime;

public record TransportDTO( LocalDateTime dateTime,
                            ShiftBL.shiftType whichShift,
                            String truckLicenseNumber,
                            String driverName,
                            String sourceAddress,
                            double overallShipmentWeight ) {
}
