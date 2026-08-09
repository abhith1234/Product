package com.ecommerce.product.commons;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class ApplicationCommonsImpl implements ApplicationCommons{
    @Autowired
    @Qualifier("restTemplate")
    private RestTemplate restTemplate;
    @Override
    public void validateToken(String token) {
        if(token == null || token.isEmpty()){
            throw new RuntimeException("Invalid token: token is empty");
        }
        String url="http://UserService/validate";
        HttpHeaders httpHeaders = new HttpHeaders();
        httpHeaders.set(HttpHeaders.AUTHORIZATION, token);
        HttpEntity<Void> responseEntity = new HttpEntity<>(httpHeaders);
        boolean isValid = restTemplate.postForObject(url, responseEntity, Boolean.class);
        if(Boolean.FALSE.equals(isValid)){
            throw new RuntimeException("Invalid token: token is empty");
        }
    }
}
