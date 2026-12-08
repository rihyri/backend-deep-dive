package com.rihyri.backend_deep_dive.week01.day01.practice.controller;

import com.rihyri.backend_deep_dive.week01.day01.practice.dto.DeliveryDto;
import com.rihyri.backend_deep_dive.week01.day01.practice.service.DeliveryService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/delivery")
@RequiredArgsConstructor
public class DeliveryController {

    private final DeliveryService deliveryService;

    /*public DeliveryController(DeliveryService deliveryService) {
        this.deliveryService = deliveryService;
    }*/

    @GetMapping("/fee")
    public DeliveryDto check_fee(@RequestParam int orderAmount, @RequestParam boolean remoteArea) {
        return deliveryService.calc_fee(orderAmount, remoteArea);
    }
}
