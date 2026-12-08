package com.rihyri.backend_deep_dive.week01.day01.practice.service;

import com.rihyri.backend_deep_dive.week01.day01.practice.dto.DeliveryDto;
import org.springframework.stereotype.Service;

@Service
public class DeliveryService {

    static final int default_delivery_fee = 3000;
    static final int remote_area_fee = 2000;

    public DeliveryDto calcFee(int orderAmount, boolean remoteArea) {

        if (orderAmount < 0) {
            throw new RuntimeException("주문 금액은 0원 이상이어야 합니다.");
        }

        int deliveryFee = calcDeliveryFee(orderAmount, remoteArea);

        DeliveryDto result = new DeliveryDto(orderAmount, remoteArea, deliveryFee, orderAmount + deliveryFee);

        return result;
    }

    private int calcDeliveryFee(int orderAmount, boolean remoteArea) {

        int deliverFee = 0;

        if (orderAmount < 50000) {
            deliverFee += default_delivery_fee;
        }

        if (remoteArea) {
            deliverFee += remote_area_fee;
        }

        return deliverFee;
    }
}
