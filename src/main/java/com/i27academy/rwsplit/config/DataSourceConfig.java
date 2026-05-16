package com.i27academy.rwsplit.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.boot.jdbc.DataSourceBuilder;

import javax.sql.DataSource;
import java.util.Map;
import java.util.HashMap;

@Configuration
public class DataSourceConfig {

    @Bean
    public DataSource writeDataSource() {
        return DataSourceBuilder.create()
                .url("jdbc:mysql://mysql-0.mysql:3306/appdb")
                .username("root")
                .password("rootpass")
                .build();
    }

    @Bean
    public DataSource readDataSource() {
        return DataSourceBuilder.create()
                .url("jdbc:mysql://mysql-1.mysql:3306/appdb")
                .username("root")
                .password("rootpass")
                .build();
    }

    @Primary
    @Bean
    public DataSource dataSource() {
        RoutingDataSource routing = new RoutingDataSource();

        Map<Object, Object> targets = new HashMap<>();
        targets.put("WRITE", writeDataSource());
        targets.put("READ", readDataSource());

        routing.setTargetDataSources(targets);
        routing.setDefaultTargetDataSource(writeDataSource());
        return routing;
    }
}

