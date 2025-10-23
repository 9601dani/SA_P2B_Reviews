package com.eatsleep.reviews.review.application.ports.output;


import com.eatsleep.reviews.review.infrastructure.outputadapter.client.dto.UserResponseDto;

import java.util.List;

public interface ListAllUserCustomersOutputPort {
    List<UserResponseDto> listAllCustomers();
}
