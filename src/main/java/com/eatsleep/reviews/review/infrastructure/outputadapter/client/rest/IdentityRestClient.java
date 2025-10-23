package com.eatsleep.reviews.review.infrastructure.outputadapter.client.rest;

import com.eatsleep.reviews.review.infrastructure.outputadapter.client.dto.UserResponseDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@FeignClient(name = "identity", url = "${client.services.auth-identity}/api/auth-identity")
public interface IdentityRestClient {

    @GetMapping("/v1/users/customers")
    List<UserResponseDto> listAllCustomers();
}
