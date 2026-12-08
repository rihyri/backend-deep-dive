package com.rihyri.backend_deep_dive.week01.day01.practice.dto;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class DeliveryDto {

    int orderAmount;

    boolean remoteArea;

    int deliveryFee;

    int totalAmount;
}
