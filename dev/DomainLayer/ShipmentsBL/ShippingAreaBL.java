package DomainLayer.ShipmentsBL;

public class ShippingAreaBL {//DELETE
    private String name;

    public ShippingAreaBL(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "Shipping Area: " + name;
    }
}
