package ru.mts.media.platform.umc.api.gql.scalar;

import graphql.language.StringValue;
import graphql.schema.Coercing;
import graphql.schema.CoercingParseLiteralException;
import graphql.schema.CoercingParseValueException;
import graphql.schema.CoercingSerializeException;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class LocalDateTimeCoercing implements Coercing<LocalDateTime, String> {
    @Override
    public String serialize(Object dataFetcherResult) throws CoercingSerializeException {
        if (dataFetcherResult instanceof LocalDateTime) {
            return ((LocalDateTime) dataFetcherResult).format(DateTimeFormatter.ISO_LOCAL_DATE_TIME);
        }
        throw new CoercingSerializeException("Not a valid LocalDateTime");
    }

    @Override
    public LocalDateTime parseValue(Object input) throws CoercingParseValueException {
        try {
            if (input instanceof String) {
                return LocalDateTime.parse((String) input, DateTimeFormatter.ISO_LOCAL_DATE_TIME);
            }
            throw new CoercingParseValueException("Not a valid LocalDateTime");
        } catch (Exception e) {
            throw new CoercingParseValueException("Not a valid LocalDateTime: " + e.getMessage());
        }
    }

    @Override
    public LocalDateTime parseLiteral(Object input) throws CoercingParseLiteralException {
        if (input instanceof StringValue) {
            try {
                return LocalDateTime.parse(((StringValue) input).getValue(), DateTimeFormatter.ISO_LOCAL_DATE_TIME);
            } catch (Exception e) {
                throw new CoercingParseLiteralException("Not a valid LocalDateTime: " + e.getMessage());
            }
        }
        throw new CoercingParseLiteralException("Not a valid LocalDateTime");
    }
}
