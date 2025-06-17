package DataAccessLayer.Site;


import DTO.SiteDTO;

import java.util.List;

public interface JdbcSite {
    public void addSite(SiteDTO dto) throws Exception;
    public List<SiteDTO> getAllSites();
    public void deleteSite(String address) throws Exception;
    public void deleteAllData();
}
