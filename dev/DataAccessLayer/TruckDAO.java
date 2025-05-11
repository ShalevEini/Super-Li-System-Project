package DataAccessLayer;

import DomainLayer.ShipmentsBL.TruckBL;
import General.LicenseType;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class TruckDAO {
    private String licenseNumber;
    private String model;
    private double maxWeight;
    private List<LicenseType> licensesRequired;
    private String licensesRequiredString;

    private boolean isPersisted = false;
    private transient TruckController controller;

    public static final String CN_LICENSE_NUMBER = "licenseNumber";
    public static final String CN_MODEL = "model";
    public static final String CN_MAX_WEIGHT = "maxWeight";
    public static final String CN_LICENSES_REQUIRED = "licensesRequired";

    public TruckDAO(TruckBL truckBL) {
        this.licenseNumber = truckBL.getLicenseNumber();
        this.model = truckBL.getModel();
        this.maxWeight = truckBL.getMaxWeight();
        this.licensesRequired = new ArrayList<>(truckBL.getTruckLicenseTypes());
        this.licensesRequiredString = convertLicenseListToString(this.licensesRequired);
        this.controller = new TruckController();
    }

    public TruckDAO(String licenseNumber, String model, double maxWeight, String licensesRequiredString) {
        this.licenseNumber = licenseNumber;
        this.model = model;
        this.maxWeight = maxWeight;
        this.licensesRequiredString = licensesRequiredString;
        this.licensesRequired = convertStringToLicenseList(licensesRequiredString);
        this.controller = new TruckController();
    }

    public String getLicenseNumber() { return licenseNumber; }
    public String getModel() { return model; }
    public double getMaxWeight() { return maxWeight; }
    public List<LicenseType> getLicensesRequired() { return new ArrayList<>(licensesRequired); }
    public String getLicensesRequiredAsString() { return licensesRequiredString; }

    public void setModel(String model) throws Exception {
        this.model = model;
        if (isPersisted) {
            controller.updateTruck(this);
        }
    }

    public void setMaxWeight(double maxWeight) throws Exception {
        this.maxWeight = maxWeight;
        if (isPersisted) {
            controller.updateTruck(this);
        }
    }

    public void setLicensesRequired(List<LicenseType> licensesRequired) throws Exception {
        this.licensesRequired = new ArrayList<>(licensesRequired);
        this.licensesRequiredString = convertLicenseListToString(this.licensesRequired);
        if (isPersisted) {
            controller.updateTruck(this);
        }
    }

    public void persist() throws Exception {
        if (isPersisted) {
            System.out.println("Object with license number " + licenseNumber + " already persisted. Use setters to update.");
            return;
        }
        controller.addTruck(this);
        this.isPersisted = true;
    }

    public void persistAfterLoad() {
        this.isPersisted = true;
    }

    public boolean isPersisted() {
        return isPersisted;
    }

    private String convertLicenseListToString(List<LicenseType> licenses) {
        if (licenses == null || licenses.isEmpty()) {
            return "";
        }
        return licenses.stream().map(Enum::name).collect(Collectors.joining(","));
    }

    private List<LicenseType> convertStringToLicenseList(String licensesStr) {
        List<LicenseType> licenses = new ArrayList<>();
        if (licensesStr != null && !licensesStr.trim().isEmpty()) {
            String[] parts = licensesStr.split(",");
            for (String part : parts) {
                if (!part.trim().isEmpty()) {
                    try {
                        licenses.add(LicenseType.valueOf(part.trim().toUpperCase()));
                    } catch (IllegalArgumentException e) {
                        System.err.println("Warning: Invalid license type '" + part + "' found in data for truck " + this.licenseNumber + ". Ignoring.");
                    }
                }
            }
        }
        return licenses;
    }

    public TruckBL toDomainObject() {
        return new TruckBL(this.licenseNumber, this.model, this.maxWeight, this.licensesRequired);
    }
}