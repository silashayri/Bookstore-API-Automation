package com.example.bookstore.core;

import io.restassured.filter.Filter;
import io.restassured.filter.FilterContext;
import io.restassured.response.Response;
import io.restassured.specification.FilterableRequestSpecification;
import io.restassured.specification.FilterableResponseSpecification;

public class RestLoggingFilter implements Filter {
    @Override
    public Response filter(FilterableRequestSpecification requestSpec, FilterableResponseSpecification responseSpec, FilterContext ctx) {
        RestLogBuffer.reset();
        String url = requestSpec.getURI();
        String method = requestSpec.getMethod();
        String reqBody = requestSpec.getBody() == null ? "" : requestSpec.getBody();
        RestLogBuffer.append("REQUEST: " + method + " " + url + "\n");
        if (!reqBody.isEmpty()) {
            RestLogBuffer.append("Request Body:\n" + reqBody + "\n");
        }
        Response response = ctx.next(requestSpec, responseSpec);
        RestLogBuffer.append("RESPONSE: " + response.getStatusLine() + "\n");
        RestLogBuffer.append("Response Body:\n" + response.getBody().asString() + "\n");
        return response;
    }
}


