package com.deliveryBoy.controller;

import com.deliveryBoy.service.KafkaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.xml.stream.Location;
import java.util.Map;

@RestController
@RequestMapping("/location")
public class KafkaController {

    @Autowired
    public KafkaService kafkaService;

    @RequestMapping("/update")
    public ResponseEntity<?> locationUpdate(){
        for(int i = 1; i < 100000; i++){
            kafkaService.locationUpdate(
                    "( " + Math.round(Math.random() * 100) + " " + Math.round(Math.random() * 100) + " )"
            );
        }
        return new ResponseEntity<>(Map.of("message", "Location Updated"), HttpStatus.OK);
    }
}
