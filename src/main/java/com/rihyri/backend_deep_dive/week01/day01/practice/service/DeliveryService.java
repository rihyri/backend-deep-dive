package com.rihyri.backend_deep_dive.week01.day01.practice.service;

import com.rihyri.backend_deep_dive.week01.day01.practice.dto.DeliveryDto;
import org.springframework.stereotype.Service;

@Service
public class DeliveryService {

    private static final int FREE_DELIVERY_THRESHOLD = 50_000;
    private static final int DEFAULT_DELIVERY_FEE = 3_000;
    private static final int REMOTE_AREA_FEE  = 2_000;

    public DeliveryDto calcFee(int orderAmount, boolean remoteArea) {

        int deliveryFee = calcDeliveryFee(orderAmount, remoteArea);

        return new DeliveryDto(orderAmount, remoteArea, deliveryFee, orderAmount + deliveryFee);
    }

    private int calcDeliveryFee(int orderAmount, boolean remoteArea) {

        int deliveryFee = 0;

        if (orderAmount < FREE_DELIVERY_THRESHOLD) {
            deliveryFee += DEFAULT_DELIVERY_FEE;
        }

        if (remoteArea) {
            deliveryFee += REMOTE_AREA_FEE;
        }

        return deliveryFee;
    }
}
