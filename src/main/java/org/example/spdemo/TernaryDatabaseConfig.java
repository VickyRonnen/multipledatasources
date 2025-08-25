package org.example.spdemo;

import com.zaxxer.hikari.HikariDataSource;
import jakarta.persistence.EntityManagerFactory;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.autoconfigure.jdbc.DataSourceProperties;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.orm.jpa.EntityManagerFactoryBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.orm.jpa.JpaTransactionManager;
import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean;
import org.springframework.transaction.PlatformTransactionManager;

import javax.sql.DataSource;

@Configuration
@EnableJpaRepositories(
        basePackages = "org.example.spdemo.ternary",
        entityManagerFactoryRef = "ternaryEntityManagerFactory",
        transactionManagerRef = "ternaryTransactionManager"
)
public class TernaryDatabaseConfig {

    @Bean
    @ConfigurationProperties("spring.datasource.ternary")
    public DataSourceProperties ternaryDataSourceProperties() {
        return new DataSourceProperties();
    }

    @Bean
    @ConfigurationProperties("spring.datasource.ternary.configuration")
    public DataSource ternaryDataSource() {
        return ternaryDataSourceProperties().initializeDataSourceBuilder()
                .type(HikariDataSource.class).build();
    }

    @Bean
    public LocalContainerEntityManagerFactoryBean ternaryEntityManagerFactory(
            EntityManagerFactoryBuilder builder,
            @Qualifier("ternaryDataSource") DataSource dataSource) {
        return builder
                .dataSource(dataSource)
                .packages("org.example.spdemo.ternary")
                .persistenceUnit("ternary")
                .build();
    }

    @Bean
    public PlatformTransactionManager ternaryTransactionManager(
            @Qualifier("ternaryEntityManagerFactory") EntityManagerFactory entityManagerFactory) {
        return new JpaTransactionManager(entityManagerFactory);
    }
}
