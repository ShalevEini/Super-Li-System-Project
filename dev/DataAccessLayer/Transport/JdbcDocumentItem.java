package DataAccessLayer.Transport;

import DTO.DocumentItemDTO;
import DomainLayer.Shift.ShiftBL;

import java.time.LocalDateTime;
import java.util.List;

public interface JdbcDocumentItem {
    public void addDocumentItem(DocumentItemDTO item) throws Exception;
    public void updateDocumentItemQuantity(DocumentItemDTO item) throws Exception;
    public void deleteDocumentItem(DocumentItemDTO item) throws Exception;
    public List<DocumentItemDTO> getDocumentsByTransport(LocalDateTime dateTime, ShiftBL.shiftType whichShift,
                                                         String driverName, String truck) throws Exception;
    public void updateDocumentItemField(DocumentItemDTO item, String columnName, String newValue) throws Exception;
    public void deleteAllDocumentItems() throws Exception;
}
