package xyz.sadiulhakim.config.db;

import jakarta.persistence.EntityManagerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.autoconfigure.jdbc.DataSourceProperties;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.orm.jpa.EntityManagerFactoryBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.env.Environment;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.Resource;
import org.springframework.core.io.support.PropertiesLoaderUtils;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.orm.jpa.JpaTransactionManager;
import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.annotation.EnableTransactionManagement;

import javax.sql.DataSource;
import java.io.IOException;
import java.util.Collections;
import java.util.Map;
import java.util.Properties;
import java.util.stream.Collectors;

@Configuration
@EnableTransactionManagement
@EnableJpaRepositories(
        basePackages = "xyz.sadiulhakim.stock.repository",
        entityManagerFactoryRef = "stockEntityManagerFactory",
        transactionManagerRef = "stockTransactionManager"
)
public class StockDatabaseConfig {


    @Bean
    @ConfigurationProperties("spring.datasource.stock")
    public DataSourceProperties stockDataSourceProperties() {
        return new DataSourceProperties();
    }

    @Bean
    public DataSource stockDataSource() {
        return stockDataSourceProperties().initializeDataSourceBuilder().build();
    }

    @Bean
    public LocalContainerEntityManagerFactoryBean stockEntityManagerFactory(
            EntityManagerFactoryBuilder builder,
            @Qualifier("stockDataSource") DataSource dataSource
    ) {

        return builder.dataSource(dataSource)
                .packages("xyz.sadiulhakim.stock.model")
                .properties(hibernateProperties())
                .persistenceUnit("stockPU")
                .build();
    }

    @Bean
    public PlatformTransactionManager stockTransactionManager(
            @Qualifier("stockEntityManagerFactory") EntityManagerFactory entityManagerFactory
    ) {
        return new JpaTransactionManager(entityManagerFactory);
    }

    private Map<String, ?> hibernateProperties() {
        try {
            Resource resource = new ClassPathResource("hibernate.properties");
            Properties properties = PropertiesLoaderUtils.loadProperties(resource);
            return properties.entrySet().stream()
                    .collect(Collectors.toMap(e -> e.getKey().toString(), Map.Entry::getValue));

        } catch (IOException e) {
            return Collections.emptyMap();
        }
    }
}
