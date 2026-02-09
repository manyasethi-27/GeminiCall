package com.example.geminicall.controller;


import com.example.geminicall.model.CallModel;
import com.example.geminicall.service.CallService;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@CrossOrigin(origins = "*")
@RestController
public class CallController {
    private final CallService service;

    public CallController(CallService service){
        this.service = service;
    }
    @PostMapping("/add-request")
    public CallModel addRequest(@RequestBody CallModel request){
        return service.addRequest(request);
    }
}
