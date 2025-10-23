package com.eatsleep.reviews.review.infrastructure.outputadapter.client.rest;

import com.eatsleep.reviews.review.infrastructure.outputadapter.client.dto.SnackResponseDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;
import java.util.UUID;

@FeignClient(name = "snacks", url = "${client.services.snacks-tickets}/api/snacks-tickets")
public interface SnacksRestClient {

    @GetMapping("/v1/snacks/cinema/{cinemaId}")
    List<SnackResponseDto> listAllSnacksByCinemaId(@PathVariable UUID cinemaId);

}
