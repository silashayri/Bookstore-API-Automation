package com.example.bookstore.core;

import com.example.bookstore.config.Config;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.config.HttpClientConfig;
import io.restassured.config.RestAssuredConfig;
import io.restassured.filter.log.LogDetail;
import io.restassured.filter.log.RequestLoggingFilter;
import io.restassured.filter.log.ResponseLoggingFilter;
import io.restassured.specification.RequestSpecification;

import static io.restassured.http.ContentType.JSON;

public final class RestClient {
    private static final RequestSpecification REQUEST_SPECIFICATION = new RequestSpecBuilder()
            .setBaseUri(Config.getBaseUrl())
            .setContentType(JSON)
            .setAccept(JSON)
            .setConfig(RestAssuredConfig.config()
                    .httpClient(HttpClientConfig.httpClientConfig()
                            .setParam("http.connection.timeout", Config.getTimeoutMs())
                            .setParam("http.socket.timeout", Config.getTimeoutMs())))
            .log(LogDetail.METHOD)
            .log(LogDetail.URI)

            .addFilter(new RequestLoggingFilter(LogDetail.ALL))
            .addFilter(new ResponseLoggingFilter(LogDetail.BODY))
            .addFilter(new RestLoggingFilter())
            .build();

    private RestClient() { }

    public static RequestSpecification requestSpec() {
        return REQUEST_SPECIFICATION;
    }
}


