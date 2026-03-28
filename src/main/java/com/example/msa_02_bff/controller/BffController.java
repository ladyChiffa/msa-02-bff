package com.example.msa_02_bff.controller;

import com.example.msa_02_bff.model.UserAggregated;
import com.example.msa_02_bff.service.BffService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;

@RestController
@RequestMapping("/api/site-bff")
@RequiredArgsConstructor
public class BffController {
    private final BffService bffService;

    @GetMapping("/user/{userId}")
    public ResponseEntity<UserAggregated> getUserAggregated(@PathVariable String userId) throws IOException {
        UserAggregated result = bffService.getUserAggregated(userId);
        return ResponseEntity.ok(result);
    }
}
