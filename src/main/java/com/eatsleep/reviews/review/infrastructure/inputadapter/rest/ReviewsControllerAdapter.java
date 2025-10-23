package com.eatsleep.reviews.review.infrastructure.inputadapter.rest;

import com.eatsleep.reviews.common.infrastructure.annotation.WebAdapter;
import com.eatsleep.reviews.review.application.ports.input.DeleteReviewByIdInputPort;
import com.eatsleep.reviews.review.application.ports.input.ListAllReviewsByTargetIdInputPort;
import com.eatsleep.reviews.review.application.ports.input.ListAllRoomsReviewsByCinemaIdInputPort;
import com.eatsleep.reviews.review.application.ports.input.ListAllSnacksReviewsByCinemaIdInputPort;
import com.eatsleep.reviews.review.infrastructure.inputadapter.dto.ReviewResponseDto;
import com.eatsleep.reviews.review.infrastructure.inputadapter.dto.TargetTypeReviewsResponseDto;
import com.eatsleep.reviews.review.infrastructure.inputadapter.mapper.ReviewRestMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("v1/reviews")
@WebAdapter
@RequiredArgsConstructor
public class ReviewsControllerAdapter {

    private final ReviewRestMapper mapper;
    private final ListAllRoomsReviewsByCinemaIdInputPort listAllRoomsReviewsByCinemaIdInputPort;
    private final ListAllSnacksReviewsByCinemaIdInputPort listAllSnacksReviewsByCinemaIdInputPort;
    private final DeleteReviewByIdInputPort deleteReviewByIdInputPort;
    private final ListAllReviewsByTargetIdInputPort listAllReviewsByTargetIdInputPort;

    @GetMapping("/target/{targetId}")
    public ResponseEntity<List<ReviewResponseDto>> listAllReviewsByTargetId(@PathVariable UUID targetId) {
        List<ReviewResponseDto> list = listAllReviewsByTargetIdInputPort
                .listAllReviewsByTargetId(targetId)
                .stream()
                .map(mapper::toReviewResponseDto)
                .toList();
        return ResponseEntity.ok(list);
    }

    @GetMapping("/cinema/{cinemaId}/rooms")
    public ResponseEntity<List<TargetTypeReviewsResponseDto>> listAllRoomsReviewsByCinemaId(@PathVariable UUID cinemaId) {
        List<TargetTypeReviewsResponseDto> list = listAllRoomsReviewsByCinemaIdInputPort
                .listAllRoomsReviewsByCinemaId(cinemaId)
                .stream()
                .map(mapper::toTargetTypeReviewsResponseDto)
                .toList();
        return ResponseEntity.ok(list);
    }

    @GetMapping("/cinema/{cinemaId}/snacks")
    public ResponseEntity<List<TargetTypeReviewsResponseDto>> listAllSnacksReviewsByCinemaId(@PathVariable UUID cinemaId) {
        List<TargetTypeReviewsResponseDto> list = listAllSnacksReviewsByCinemaIdInputPort
                .listAllSnacksReviewsByCinema(cinemaId)
                .stream()
                .map(mapper::toTargetTypeReviewsResponseDto)
                .toList();
        return ResponseEntity.ok(list);
    }

    @DeleteMapping("/{reviewId}" )
    public ResponseEntity<Void> deleteReviewById(@PathVariable UUID reviewId) {
        deleteReviewByIdInputPort.deleteReviewById(reviewId);
        return ResponseEntity.noContent().build();
    }
}
