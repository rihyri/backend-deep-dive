package com.rihyri.backend_deep_dive.week01.day01.practice.controller;

import com.rihyri.backend_deep_dive.week01.day01.practice.dto.DeliveryDto;
import com.rihyri.backend_deep_dive.week01.day01.practice.service.DeliveryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/delivery")
@RequiredArgsConstructor
public class DeliveryController {

    private final DeliveryService deliveryService;

    @GetMapping("/fee")
    public DeliveryDto checkFee(@RequestParam int orderAmount, @RequestParam(defaultValue = "false") boolean remoteArea) {

        if (orderAmount < 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "주문 금액은 0원 이상이어야 합니다.");
        }

        return deliveryService.calcFee(orderAmount, remoteArea);
    }
}
