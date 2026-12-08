package com.rihyri.backend_deep_dive.week01.day01.practice.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
public class DeliveryDto {

    private final int orderAmount;

    private final boolean remoteArea;

    private final int deliveryFee;

    private final int totalAmount;

    public DeliveryDto(int orderAmount, boolean remoteArea, int deliveryFee, int totalAmount) {
        this.orderAmount = orderAmount;
        this.remoteArea = remoteArea;
        this.deliveryFee = deliveryFee;
        this.totalAmount = totalAmount;
    }
}
