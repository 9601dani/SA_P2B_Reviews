package com.eatsleep.reviews.review.domain.model;

import com.eatsleep.reviews.review.domain.enums.ReviewTargetType;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;


import java.time.Instant;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
class ReviewDomainEntityTest {

    private static final UUID ID = UUID.randomUUID();
    private static final UUID USER_ID = UUID.randomUUID();
    private static final UUID TARGET_ID = UUID.randomUUID();
    private static final ReviewTargetType TARGET_TYPE = ReviewTargetType.MOVIE;
    private static final String TITLE = "Buena experiencia";
    private static final int RATING = 5;
    private static final String COMMENT = "Excelente servicio y calidad en general";
    private static final Instant CREATED = Instant.now();
    private static final Instant UPDATED = Instant.now();

    private static final String USERNAME = "Elvis Tester";



    @Test
    @DisplayName("Constructor completo debe asignar correctamente todos los campos")
    void shouldCreateEntityWithFullConstructor() {
        // Arrange (AAA)
        // Datos provistos arriba como constantes

        // Act
        ReviewDomainEntity entity = new ReviewDomainEntity(
                ID,
                USER_ID,
                TARGET_ID,
                TARGET_TYPE,
                TITLE,
                RATING,
                COMMENT,
                CREATED,
                UPDATED
        );

        // Assert
        assertEquals(ID, entity.getId());
        assertEquals(USER_ID, entity.getUserId());
        assertEquals(TARGET_ID, entity.getTargetId());
        assertEquals(TARGET_TYPE, entity.getTargetType());
        assertEquals(TITLE, entity.getTitle());
        assertEquals(RATING, entity.getRating());
        assertEquals(COMMENT, entity.getComment());
        assertEquals(CREATED, entity.getCreatedAt());
        assertEquals(UPDATED, entity.getUpdatedAt());
    }



    @Test
    @DisplayName("Constructor sin ID debe generar createdAt y updatedAt automáticamente")
    void shouldCreateEntityWithAutoTimestamps() {
        // Arrange + Act
        ReviewDomainEntity entity = new ReviewDomainEntity(
                USER_ID,
                TARGET_ID,
                TARGET_TYPE,
                TITLE,
                RATING,
                COMMENT
        );

        // Assert
        assertNull(entity.getId());
        assertEquals(USER_ID, entity.getUserId());
        assertEquals(TARGET_ID, entity.getTargetId());
        assertEquals(TARGET_TYPE, entity.getTargetType());
        assertEquals(TITLE, entity.getTitle());
        assertEquals(RATING, entity.getRating());
        assertEquals(COMMENT, entity.getComment());

        assertNotNull(entity.getCreatedAt());
        assertNotNull(entity.getUpdatedAt());
    }



    @Test
    @DisplayName("setUserName() debe asignar correctamente el nombre de usuario")
    void shouldSetUserNameCorrectly() {
        // Arrange
        ReviewDomainEntity entity = new ReviewDomainEntity(
                USER_ID,
                TARGET_ID,
                TARGET_TYPE,
                TITLE,
                RATING,
                COMMENT
        );

        // Act
        entity.setUserName(USERNAME);

        // Assert
        assertEquals(USERNAME, entity.getUserName());
    }
}
