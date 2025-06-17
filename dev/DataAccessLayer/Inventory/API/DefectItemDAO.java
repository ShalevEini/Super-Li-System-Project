package DataAccessLayer.Inventory.API;

import DTO.Inventory.DefectItemDTO;

import java.sql.Date;
import java.sql.SQLException;
import java.util.List;

public interface DefectItemDAO {
    DefectItemDTO save(DefectItemDTO o) throws SQLException;
    DefectItemDTO find(String name, Date date, String type) throws SQLException;
    List<DefectItemDTO> findAll() throws SQLException; // empty list if none
    void delete(String name, Date date, String type) throws SQLException;
    void deleteAll() throws SQLException; // delete all defect items
    void addAmount(String name, Date date, String type, int amount) throws SQLException; // add amount to defect item
}