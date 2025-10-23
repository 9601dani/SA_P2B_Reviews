package com.eatsleep.reviews.review.infrastructure.outputadapter.client;

import com.eatsleep.reviews.common.infrastructure.exception.ExternalServiceException;
import com.eatsleep.reviews.review.application.ports.output.FindingAllRoomsByCinemaIdOutputPort;
import com.eatsleep.reviews.review.application.ports.output.FindingAllSnacksByCinemaIdOutputPort;
import com.eatsleep.reviews.review.application.ports.output.ListAllUserCustomersOutputPort;
import com.eatsleep.reviews.review.domain.model.TargetTypeReviewsDomainEntity;
import com.eatsleep.reviews.review.infrastructure.outputadapter.client.dto.UserResponseDto;
import com.eatsleep.reviews.review.infrastructure.outputadapter.client.mapper.ReviewsClientMapper;
import com.eatsleep.reviews.review.infrastructure.outputadapter.client.rest.CinemaRestClient;
import com.eatsleep.reviews.review.infrastructure.outputadapter.client.rest.IdentityRestClient;
import com.eatsleep.reviews.review.infrastructure.outputadapter.client.rest.SnacksRestClient;
import feign.FeignException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ReviewsClientOutputAdapter implements FindingAllRoomsByCinemaIdOutputPort, FindingAllSnacksByCinemaIdOutputPort,
        ListAllUserCustomersOutputPort {

    private final CinemaRestClient cinemaRestClient;
    private final ReviewsClientMapper mapper;
    private final SnacksRestClient snacksRestClient;
    private final IdentityRestClient identityRestClient;



    @Override
    public List<TargetTypeReviewsDomainEntity> findAllByCinemaId(UUID cinemaId) {
        try {
            return cinemaRestClient.findAllRoomByCinemaId(cinemaId)
                    .stream()
                    .map(mapper::toDomainTypeRoom)
                    .toList();
        }catch (FeignException e) {
            throw new ExternalServiceException("No se pudo obtener las salas para las opiniones.");
        }
    }

    @Override
    public List<TargetTypeReviewsDomainEntity> findAllSnacksByCinemaId(UUID cinemaId) {
        try {
            return snacksRestClient.listAllSnacksByCinemaId(cinemaId)
                    .stream()
                    .map(mapper::toDomainTypeSnack)
                    .toList();
        }catch (FeignException e) {
            throw new ExternalServiceException("No se pudo obtener los snakcs para las opiniones.");
        }
    }

    @Override
    public List<UserResponseDto> listAllCustomers() {
        try {
            return identityRestClient.listAllCustomers();
        }catch (FeignException e) {
            e.getStackTrace();
            throw new ExternalServiceException("No se pudo obtener a los clientes para las opiniones.");
        }
    }
}
