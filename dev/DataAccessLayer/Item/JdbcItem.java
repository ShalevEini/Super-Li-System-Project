package DataAccessLayer.Item;

import DTO.ItemDTO;

import java.util.List;

public interface JdbcItem {
    public void addItem(ItemDTO ItemDTO)throws Exception;
    public List<ItemDTO> getAllItems();
    public void deleteItemByName(String name)throws Exception;
    public void deleteAllData();
}
