package org.example.superprices.dto;


public class PromoPOJO {
    private Long Id;
    private String startStation;
    private String endStation;
    private String startDate;
    private String endDate;
    private String price;
    private String startHour;
    private String endHour;

    public Long getId() {
        return Id;
    }

    public void setId(Long id) {
        Id = id;
    }

    public String getStartStation() {
        return startStation;
    }

    public void setStartStation(String startStation) {
        this.startStation = startStation;
    }

    public String getEndStation() {
        return endStation;
    }

    public void setEndStation(String endStation) {
        this.endStation = endStation;
    }

    public String getStartDate() {
        return startDate;
    }

    public void setStartDate(String startDate) {
        this.startDate = startDate;
    }

    public String getEndDate() {
        return endDate;
    }

    public void setEndDate(String endDate) {
        this.endDate = endDate;
    }

    public String getPrice() {
        return price;
    }

    public void setPrice(String price) {
        this.price = price;
    }

    public String getStartHour() {
        return startHour;
    }

    public void setStartHour(String startHour) {
        this.startHour = startHour;
    }

    public String getEndHour() {
        return endHour;
    }

    public void setEndHour(String endHour) {
        this.endHour = endHour;
    }

    public PromoPOJO() {
    }

    public PromoPOJO(Long id, String startStation, String endStation, String startDate, String endDate, String price, String startHour, String endHour) {
        Id = id;
        this.startStation = startStation;
        this.endStation = endStation;
        this.startDate = startDate;
        this.endDate = endDate;
        this.price = price;
        this.startHour = startHour;
        this.endHour = endHour;
    }

    @Override
    public String toString() {
        return  "<ul>"+" Dzień: "+ startDate+ " " +startStation +
                "("+startHour+")" +
                " - " + endStation +
                "(" + endHour + ")" +
                " " + price + "</ul>";
    }
}


