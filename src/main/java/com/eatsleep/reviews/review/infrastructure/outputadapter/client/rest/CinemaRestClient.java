package com.eatsleep.reviews.review.infrastructure.outputadapter.client.rest;

import com.eatsleep.reviews.review.infrastructure.outputadapter.client.dto.RoomResponseDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;
import java.util.UUID;

@FeignClient(name = "cinema", url = "${client.services.cinema}/api/cinema")
public interface CinemaRestClient {

    @GetMapping("/v1/rooms/cinema/{cinemaId}")
    List<RoomResponseDto> findAllRoomByCinemaId(@PathVariable UUID cinemaId);

}
