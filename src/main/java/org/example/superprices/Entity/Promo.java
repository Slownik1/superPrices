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

    private String startStation;
    private String endStation;
    private LocalDate startDate;
    private LocalDate endDate;
    private LocalTime startHour;
    private LocalTime endHour;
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

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }

    public LocalTime getStartHour() {
        return startHour;
    }

    public void setStartHour(LocalTime startHour) {
        this.startHour = startHour;
    }

    public LocalTime getEndHour() {
        return endHour;
    }

    public void setEndHour(LocalTime endHour) {
        this.endHour = endHour;
    }

    public String getPrice() {
        return price;
    }

    public void setPrice(String price) {
        this.price = price;
    }

    @Override
    public String toString() {
        return "Promo{" +
                "Id=" + Id +
                ", startStation='" + startStation + '\'' +
                ", endStation='" + endStation + '\'' +
                ", startDate=" + startDate +
                ", endDate=" + endDate +
                ", stratHour=" + stratHour +
                ", endHour=" + endHour +
                ", price='" + price + '\'' +
                '}';
    }
}
