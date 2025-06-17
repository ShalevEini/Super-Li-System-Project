package DataAccessLayer.Transport;

import DTO.TransportDTO;

import java.util.List;

public interface JdbcTransport {
    public void addTransport(TransportDTO dto) throws Exception;
    public void removeTransport(TransportDTO dto) throws Exception;
    public void updateStringField(TransportDTO dto, String columnName, String newValue) throws Exception;
    public void updateShipmentWeight(TransportDTO dto, double newWeight) throws Exception;
    public List<TransportDTO> getAllTransports() throws Exception;
    public void deleteAllTransports() throws Exception;
}
