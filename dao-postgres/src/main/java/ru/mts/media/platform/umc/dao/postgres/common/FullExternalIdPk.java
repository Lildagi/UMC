package ru.mts.media.platform.umc.dao.postgres.common;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.io.Serializable;

@Data
@AllArgsConstructor
public class FullExternalIdPk implements Serializable {
    private String brand;
    private String provider;
    private String externalId;
}
