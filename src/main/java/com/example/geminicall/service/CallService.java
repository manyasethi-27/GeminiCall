package com.example.geminicall.service;


import com.example.geminicall.model.CallModel;
import com.example.geminicall.repository.CallRepository;
import org.springframework.stereotype.Service;

@Service
public class CallService {
    private final CallRepository repository;

    public CallService(CallRepository repository){
        this.repository = repository;
    }
    public CallModel addRequest(CallModel request){

//        String response = "This is the response from Gemini";
//
//        request.setResponse(response);

        return repository.save(request);
    }
}

