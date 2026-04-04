package org.example.superprices.DTO;


public class PromoPOJO {
    private Long Id;
    private String startStation;
    private String endStation;
    private String startDate;
    private String endDate;
    private String price;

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

    public PromoPOJO() {
    }

    public PromoPOJO(Long id, String startStation, String endStation, String startDate, String endDate, String price) {
        Id = id;
        this.startStation = startStation;
        this.endStation = endStation;
        this.startDate = startDate;
        this.endDate = endDate;
        this.price = price;
    }

    @Override
    public String toString() {
        return "PromoPOJO{" +
                "Id=" + Id +
                ", startStation='" + startStation + '\'' +
                ", endStation='" + endStation + '\'' +
                ", startDate='" + startDate + '\'' +
                ", endDate='" + endDate + '\'' +
                ", price='" + price + '\'' +
                '}';
    }
}


