package DomainLayer;

import java.util.HashMap;
import java.util.Hashtable;
import java.util.Map;

public class SiteFacade {
    private Map<String , SiteBL> sites;

    public SiteFacade() {
        this.sites = new Hashtable<String, SiteBL>();
    }
    public SiteBL getSite(String siteId) {
        return sites.get(siteId);
    }
    public void addSite(String siteId, SiteBL site) {
        sites.put(siteId, site);
    }
    public void removeSite(String siteId) {
        sites.remove(siteId);
    }
    public void updateSite(String siteId, SiteBL site) {
        sites.put(siteId, site);
    }
    public Map<String, SiteBL> getAllSites() {
        return sites;
    }
    public void setSites(Map<String, SiteBL> sites) {
        this.sites = sites;
    }
    public Map<String, SiteBL> getSites() {
        return sites;
    }
    public void setSite(String siteId, SiteBL site) {
        this.sites.put(siteId, site);
    }
    public SiteBL getSiteById(String siteId) {
        return sites.get(siteId);
    }
}
