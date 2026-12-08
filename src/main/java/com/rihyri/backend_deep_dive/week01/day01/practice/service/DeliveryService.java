package com.rihyri.backend_deep_dive.week01.day01.practice.service;

import com.rihyri.backend_deep_dive.week01.day01.practice.dto.DeliveryDto;
import org.springframework.stereotype.Service;

@Service
public class DeliveryService {

    public DeliveryDto calc_fee(int orderAmount, boolean remoteArea) {

        DeliveryDto result = new DeliveryDto();

        int totalAmount = orderAmount;
        int deliveryFee = 0;

        if (orderAmount < 50000) {
            totalAmount += 3000;
            deliveryFee += 3000;
        }

        if (remoteArea == true) {
            totalAmount += 2000;
            deliveryFee += 2000;
        }

        result.setOrderAmount(orderAmount);
        result.setRemoteArea(remoteArea);
        result.setDeliveryFee(deliveryFee);
        result.setTotalAmount(totalAmount);

        return result;
    }
}
