package com.education.schedule.Config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.r2dbc.connection.R2dbcTransactionManager;
import org.springframework.transaction.ReactiveTransactionManager;
import org.springframework.transaction.reactive.TransactionalOperator;
import org.springframework.web.reactive.function.client.WebClient;
import io.r2dbc.spi.ConnectionFactory;

@Configuration
public class Config {
    
    @Bean(name = "webclientapi")
    @Primary
    public WebClient webClient(WebClient.Builder builder) {
        return builder.build();
    }

    // @Bean(name = "webclientelastic")
    // public WebClient weblcientElastic(WebClient.Builder builder){
    //     return builder.baseUrl("http://localhost:9200").build();
    // }

    @Bean
    public R2dbcTransactionManager transactionManager(ConnectionFactory connectionFactory) {
        return new R2dbcTransactionManager(connectionFactory);
    }

    @Bean
    public TransactionalOperator transactionalOperator(ReactiveTransactionManager transactionManager) {
        return TransactionalOperator.create(transactionManager);
    }


}
