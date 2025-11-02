package com.eatsleep.reviews.review.infrastructure.inputadapter.rest;

import com.eatsleep.reviews.common.infrastructure.annotation.WebAdapter;
import com.eatsleep.reviews.review.application.ports.input.*;
import com.eatsleep.reviews.review.application.usecase.createreview.CreateReviewDto;
import com.eatsleep.reviews.review.application.usecase.reporting.ReportingRangeDto;
import com.eatsleep.reviews.review.domain.model.ReviewDomainEntity;
import com.eatsleep.reviews.review.infrastructure.inputadapter.dto.ReportingRangeRequestDto;
import com.eatsleep.reviews.review.infrastructure.inputadapter.dto.ReviewRequestDto;
import com.eatsleep.reviews.review.infrastructure.inputadapter.dto.ReviewResponseDto;
import com.eatsleep.reviews.review.infrastructure.inputadapter.dto.TargetTypeReviewsResponseDto;
import com.eatsleep.reviews.review.infrastructure.inputadapter.mapper.ReviewRestMapper;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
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
    private final CreatingReviewInputPort creatingReviewInputPort;
    private final ReportingReviewsRoomsByCinemaIdRangeInputPort reportingReviewsRoomsByCinemaIdRangeInputPort;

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

    @Operation(
            summary = "Registrar nueva review",
            description = "Devuelve la información de la review correspondiente."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Review creada"),
            @ApiResponse(responseCode = "404", description = "Review no creada")
    })
    @PostMapping
    @Transactional
    public ResponseEntity<ReviewResponseDto> createReview(@RequestBody ReviewRequestDto createRequest) {
        CreateReviewDto objectAdaptedFromRestToDomain = createRequest.toDomain();

        ReviewDomainEntity newRev = creatingReviewInputPort.save(objectAdaptedFromRestToDomain);

        ReviewResponseDto response = mapper.toReviewResponseDto(newRev);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    // reportes
    @PostMapping("/reports/range/cinema/rooms")
    public ResponseEntity<List<TargetTypeReviewsResponseDto>> reportReviewsRoomsByCinemaIdRange(@RequestBody @Valid ReportingRangeRequestDto request) {

        ReportingRangeDto reportCase = request.toCase();
        var report = reportingReviewsRoomsByCinemaIdRangeInputPort
                .reportingReviewsRoomsByCinemaIdRange(reportCase)
                .stream()
                .map(mapper::toTargetTypeReviewsResponseDto)
                .toList();

        return ResponseEntity.ok(report);
    }

    @GetMapping("/reports/cinema/{cinemaId}/rooms")
    public ResponseEntity<List<TargetTypeReviewsResponseDto>> reportReviewsRoomsByCinemaId(@PathVariable UUID cinemaId) {
        List<TargetTypeReviewsResponseDto> list = listAllRoomsReviewsByCinemaIdInputPort
                .listAllRoomsReviewsByCinemaId(cinemaId)
                .stream()
                .map(mapper::toTargetTypeReviewsResponseDto)
                .toList();
        return ResponseEntity.ok(list);
    }

}
