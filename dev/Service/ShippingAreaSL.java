package Service;

import DomainLayer.ShippingAreaBL;

public class ShippingAreaSL {
    private String name;

    public ShippingAreaSL(ShippingAreaBL area) {
        this.name = area.getName();
    }

    public String getName() {
        return name;
    }
}
