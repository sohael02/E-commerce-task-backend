package com.student.ecommerce.model;

import jakarta.persistence.Embeddable;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;

@Embeddable
public class Rating {
    @DecimalMin(value = "0.0", message = "Rating must be 0 or above")
    @DecimalMax(value = "5.0", message = "Rating must not exceed 5")
    private Double rate;

    @Min(value = 0, message = "Rating count must be 0 or above")
    private Integer count;

    public Rating() {}

    public Rating(Double rate, Integer count) {
        this.rate = rate;
        this.count = count;
    }

    public Double getRate() { return rate; }
    public void setRate(Double rate) { this.rate = rate; }
    public Integer getCount() { return count; }
    public void setCount(Integer count) { this.count = count; }
}
