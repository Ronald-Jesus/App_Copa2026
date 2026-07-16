package br.uniceub.ads.pdm.app_copa2026.pojo;

public class DateModel {
    private String dayName;
    private String dayNumber;
    private String fullDate; // Formato YYYY-MM-DD para o banco
    private boolean isSelected;

    public DateModel(String dayName, String dayNumber, String fullDate, boolean isSelected) {
        this.dayName = dayName;
        this.dayNumber = dayNumber;
        this.fullDate = fullDate;
        this.isSelected = isSelected;
    }

    public String getDayName() { return dayName; }
    public String getDayNumber() { return dayNumber; }
    public String getFullDate() { return fullDate; }
    public boolean isSelected() { return isSelected; }
    public void setSelected(boolean selected) { isSelected = selected; }
}