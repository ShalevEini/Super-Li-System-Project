package BuisnessLayer.Inventory;

import DTO.Inventory.DefectItemDTO;

import java.util.Date;

public class DefectItem {

    private String name;
    private Date date;
    private int amount;

    public enum DefectType {
        EXPIRED,
        DAMAGED
    }

    private DefectType defectType;

    public DefectItem(String name, Date date, int amount, DefectType defectType) {
        this.name = name;
        // date rounding to the nearest day
        this.date = new Date(date.getTime() / (1000 * 60 * 60 * 24) * (1000 * 60 * 60 * 24));
        this.amount = amount;
        this.defectType = defectType;
    }

    public DefectItem(String name, Date date, int amount) {
        this(name, date, amount, DefectType.DAMAGED); // Default to DAMAGED if not specified
    }

    public String getName() {
        return name;
    }

    public Date getDate() {
        return date;
    }

    public int getAmount() {
        return amount;
    }

    public void increaseAmount(int amount) {
        this.amount += amount;
    }

    public DefectType getDefectType() {
        return defectType;
    }

    public void setDefectType(DefectType defectType) {
        this.defectType = defectType;
    }

    ///

    public DefectItemDTO toDTO() {
        DefectItemDTO defectItemDTO = new DefectItemDTO();
        defectItemDTO.name = this.name;
        defectItemDTO.date = new java.sql.Date(this.date.getTime());
        defectItemDTO.amount = this.amount;
        defectItemDTO.type = this.defectType.name();

        return defectItemDTO;
    }

    public DefectItem(DefectItemDTO dto) {
        this.name = dto.name;
        this.date = new Date(dto.date.getTime());
        this.amount = dto.amount;
        this.defectType = DefectType.valueOf(dto.type);
    }
    @Override
    public String toString() {
        return String.format(
                "Defective Item:\n" +
                        "• Name       : %s\n" +
                        "• Date       : %tF\n" +
                        "• Amount     : %d\n" +
                        "• Defect Type: %s",
                name, date, amount, defectType
        );
    }

}
