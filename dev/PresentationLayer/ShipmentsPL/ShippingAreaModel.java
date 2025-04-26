package PresentationLayer.ShipmentsPL;

import Service.ShippingAreaSL;

public class ShippingAreaModel {
    private String name;

    public ShippingAreaModel(ShippingAreaSL area) {
        this.name = area.getName();
    }

    public String getName() {
        return name;
    }

    public String toString() {
        return "Shipping Area: " + name;
    }
}
