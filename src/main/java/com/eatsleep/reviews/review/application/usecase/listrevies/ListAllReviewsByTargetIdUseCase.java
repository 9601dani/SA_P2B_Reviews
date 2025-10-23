package com.eatsleep.reviews.review.application.usecase.listrevies;

import com.eatsleep.reviews.common.application.annotations.UseCase;
import com.eatsleep.reviews.review.application.ports.input.ListAllReviewsByTargetIdInputPort;
import com.eatsleep.reviews.review.application.ports.output.FindingAllReviewsByTargetIdOutputPort;
import com.eatsleep.reviews.review.application.ports.output.ListAllUserCustomersOutputPort;
import com.eatsleep.reviews.review.domain.model.ReviewDomainEntity;
import com.eatsleep.reviews.review.infrastructure.outputadapter.client.dto.UserResponseDto;
import lombok.RequiredArgsConstructor;

import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.stream.Collectors;

@UseCase
@RequiredArgsConstructor
public class ListAllReviewsByTargetIdUseCase implements ListAllReviewsByTargetIdInputPort {

    private final FindingAllReviewsByTargetIdOutputPort findingAllReviewsByTargetIdOutputPort;
    private final ListAllUserCustomersOutputPort listAllUserCustomersOutputPort;

    @Override
    public List<ReviewDomainEntity> listAllReviewsByTargetId(UUID targetId) {
        // Obtener usuarios una sola vez
        List<UserResponseDto> users = listAllUserCustomersOutputPort.listAllCustomers();

        // Convertir lista de usuarios en un Map<userId, fullName> para búsqueda O(1)
        Map<UUID, String> userNameById = users.stream()
                .collect(Collectors.toMap(UserResponseDto::id, UserResponseDto::fullName));

        // Obtener las reviews del target
        List<ReviewDomainEntity> reviews = findingAllReviewsByTargetIdOutputPort.findAllReviewsByTargetId(targetId);

        for (ReviewDomainEntity review : reviews) {
            String userName = userNameById.get(review.getUserId());
            if (userName != null) {
                review.setUserName(userName);
            }
        }

        return reviews;
    }

}
