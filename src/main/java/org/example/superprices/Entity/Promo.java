package org.example.superprices.Entity;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Table(
    name = "promo",
    uniqueConstraints = @UniqueConstraint(
        columnNames = {"startStation", "endStation", "startDate"}
    )
)
public class Promo {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long Id;

    @Column(name = "start_station")
    private String startStation;
    @Column(name = "end_station")
    private String endStation;
    @Column(name = "start_date")
    private String startDate;
    @Column(name = "end_date")
    private String endDate;
    @Column(name = "start_hour")
    private String startHour;
    @Column(name = "end_hour")
    private String endHour;
    @Column(name = "price")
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

    public String getPrice() {
        return price;
    }

    public void setPrice(String price) {
        this.price = price;
    }


    public Promo() {
    }

    @Override
    public String toString() {
        return "Promo{" +
                "Id=" + Id +
                ", startStation='" + startStation + '\'' +
                ", endStation='" + endStation + '\'' +
                ", startDate=" + startDate +
                ", endDate=" + endDate +
                ", stratHour=" + startHour +
                ", endHour=" + endHour +
                ", price='" + price + '\'' +
                '}';
    }
}
