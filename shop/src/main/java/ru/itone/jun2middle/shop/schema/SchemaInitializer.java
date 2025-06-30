package ru.itone.jun2middle.shop.schema;

import org.springframework.beans.BeansException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.beans.factory.config.BeanPostProcessor;
import org.springframework.stereotype.Component;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

@Component
public class SchemaInitializer implements BeanPostProcessor {

    @Value("${spring.liquibase.default-schema}")
    private String schemaName;

    private final static String CREATE_SCHEMA_SQL = "CREATE SCHEMA IF NOT EXISTS";

    @Override
    public Object postProcessAfterInitialization(Object bean, String beanName) throws BeansException {
        if (bean instanceof DataSource) {
            DataSource dataSource = (DataSource) bean;
            try(Connection con = dataSource.getConnection()) {
                Statement statement = con.createStatement();
                statement.execute(String.format("%s %s", CREATE_SCHEMA_SQL, schemaName));
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        }

        return BeanPostProcessor.super.postProcessAfterInitialization(bean, beanName);
    }
}
