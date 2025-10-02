package ru.mts.media.platform.umc.api.gql;

import graphql.schema.GraphQLScalarType;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import org.springframework.graphql.execution.RuntimeWiringConfigurer;
import ru.mts.media.platform.umc.api.gql.coercing.DateTimeCoercing;

@Configuration
@Profile("!migrator")
public class GraphqlSpringConfig {

    @Bean
    public RuntimeWiringConfigurer runtimeWiringConfigurer() {
        return wiringBuilder -> wiringBuilder
                .scalar(dateTimeScalar());
    }

    @Bean
    public GraphQLScalarType dateTimeScalar() {
        return GraphQLScalarType.newScalar()
                .name("DateTime")
                .description("Java 8 LocalDateTime as scalar")
                .coercing(new DateTimeCoercing())
                .build();
    }
}
