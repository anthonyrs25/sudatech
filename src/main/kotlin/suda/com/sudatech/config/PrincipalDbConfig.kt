package suda.com.sudatech.config

import jakarta.persistence.EntityManagerFactory
import org.springframework.beans.factory.annotation.Qualifier
import org.springframework.boot.context.properties.ConfigurationProperties
import org.springframework.boot.jdbc.autoconfigure.DataSourceProperties
import org.springframework.boot.jpa.EntityManagerFactoryBuilder
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.context.annotation.Primary
import org.springframework.data.jpa.repository.config.EnableJpaRepositories
import org.springframework.orm.jpa.JpaTransactionManager
import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean
import org.springframework.transaction.PlatformTransactionManager
import javax.sql.DataSource

// Base principal (sudatech): repositorios de "repository", entidades de "model"
@Configuration
@EnableJpaRepositories(
    basePackages = ["suda.com.sudatech.repository"],
    entityManagerFactoryRef = "principalEntityManagerFactory",
    transactionManagerRef = "principalTransactionManager"
)
class PrincipalDbConfig {

    // Lee url, username y password de spring.datasource
    @Bean
    @Primary
    @ConfigurationProperties("spring.datasource")
    fun principalDataSourceProperties(): DataSourceProperties = DataSourceProperties()

    @Bean
    @Primary
    fun principalDataSource(
        @Qualifier("principalDataSourceProperties") properties: DataSourceProperties
    ): DataSource = properties.initializeDataSourceBuilder().build()

    @Bean
    @Primary
    fun principalEntityManagerFactory(
        builder: EntityManagerFactoryBuilder,
        @Qualifier("principalDataSource") dataSource: DataSource
    ): LocalContainerEntityManagerFactoryBean =
        builder
            .dataSource(dataSource)
            .packages("suda.com.sudatech.model")
            .persistenceUnit("principal")
            .build()

    @Bean
    @Primary
    fun principalTransactionManager(
        @Qualifier("principalEntityManagerFactory") emf: EntityManagerFactory
    ): PlatformTransactionManager = JpaTransactionManager(emf)
}