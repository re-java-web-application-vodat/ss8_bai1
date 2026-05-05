package com.session8_btap1.controller;

import com.session8_btap1.dto.AddressDto;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/address")
public class UserController {

    @PostMapping("/update")
    public ResponseEntity<?> updateAddress(@Valid @RequestBody AddressDto addressDto) {

        // Giả lập lưu DB
        System.out.println("Receiver: " + addressDto.getReceiverName());
        System.out.println("Address: " + addressDto.getDetailedAddress());

        return ResponseEntity.ok("Cập nhật địa chỉ thành công!");
    }
}
