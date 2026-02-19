package io.github.flaviodotcom.controller;

import io.github.flaviodotcom.service.EventTransferService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/events")
public class EventController {

    @Autowired
    EventTransferService eventTransferService;


    @PostMapping(path = "/transfer")
    public ResponseEntity<?> transferEvents(@RequestParam(value = "range", defaultValue = "100000", required = false) long range) {
        eventTransferService.transferData(range);
        return ResponseEntity.ok("Migração concluída!");
    }
}
