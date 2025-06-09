package DataAccessLayer.Truck;

import DTO.TruckDTO;

import java.util.List;

public interface TruckJdbc {
    public void addTruckBasic(TruckDTO dto) throws Exception;
    public List<TruckDTO> getAllTrucks();
    public void deleteTruck(String licenseNumber) throws Exception;
    public void deleteAllData();
}
