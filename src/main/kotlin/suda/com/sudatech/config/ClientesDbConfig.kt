package suda.com.sudatech.config

import jakarta.persistence.EntityManagerFactory
import org.flywaydb.core.Flyway
import org.springframework.beans.factory.annotation.Qualifier
import org.springframework.boot.context.properties.ConfigurationProperties
import org.springframework.boot.jdbc.autoconfigure.DataSourceProperties
import org.springframework.boot.jpa.EntityManagerFactoryBuilder
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.data.jpa.repository.config.EnableJpaRepositories
import org.springframework.orm.jpa.JpaTransactionManager
import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean
import org.springframework.transaction.PlatformTransactionManager
import javax.sql.DataSource

// Base de clientes (sudatech_clientes): todo lo del paquete "cliente"
@Configuration
@EnableJpaRepositories(
    basePackages = ["suda.com.sudatech.cliente"],
    entityManagerFactoryRef = "clientesEntityManagerFactory",
    transactionManagerRef = "clientesTransactionManager"
)
class ClientesDbConfig {

    // Lee url, username y password de app.datasource.clientes
    @Bean
    @ConfigurationProperties("app.datasource.clientes")
    fun clientesDataSourceProperties(): DataSourceProperties = DataSourceProperties()

    // Abre la conexión y corre las migraciones de db/clientes antes de que Hibernate valide
    @Bean
    fun clientesDataSource(
        @Qualifier("clientesDataSourceProperties") properties: DataSourceProperties
    ): DataSource {
        val dataSource = properties.initializeDataSourceBuilder().build()
        Flyway.configure()
            .dataSource(dataSource)
            .locations("classpath:db/clientes")
            .load()
            .migrate()
        return dataSource
    }

    @Bean
    fun clientesEntityManagerFactory(
        builder: EntityManagerFactoryBuilder,
        @Qualifier("clientesDataSource") dataSource: DataSource
    ): LocalContainerEntityManagerFactoryBean =
        builder
            .dataSource(dataSource)
            .packages("suda.com.sudatech.cliente")
            .persistenceUnit("clientes")
            .build()

    @Bean
    fun clientesTransactionManager(
        @Qualifier("clientesEntityManagerFactory") emf: EntityManagerFactory
    ): PlatformTransactionManager = JpaTransactionManager(emf)
}