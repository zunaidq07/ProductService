package org.example.productservice.security.services;

import org.example.productservice.security.dtos.User;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class AuthenticationService {

    private RestTemplate restTemplate;

    public AuthenticationService(RestTemplate restTemplate){
        this.restTemplate = restTemplate;
    }

    public boolean authenticate(String token){
        ResponseEntity<User> responseEntity = restTemplate.postForEntity(
                ("http://localhost:9000/auth/validate") + token,
                null,
                User.class
        );

        if(responseEntity.getBody() != null){
            return true;
        }
        return false;
    }


}
