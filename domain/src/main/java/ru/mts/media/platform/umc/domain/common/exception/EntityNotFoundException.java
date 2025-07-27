package ru.mts.media.platform.umc.domain.common.exception;

/**
 * Исключение, выбрасываемое когда сущность не найдена.
 */
public class EntityNotFoundException extends RuntimeException {
    public EntityNotFoundException(String message) {
        super(message);
    }
}
