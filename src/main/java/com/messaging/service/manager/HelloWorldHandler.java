package com.messaging.service.manager;

import com.amazonaws.services.lambda.runtime.Context;
import com.amazonaws.services.lambda.runtime.RequestHandler;
import com.amazonaws.services.lambda.runtime.events.APIGatewayV2HTTPEvent;
import com.amazonaws.services.lambda.runtime.events.APIGatewayV2HTTPResponse;

import java.util.Map;

public class HelloWorldHandler implements RequestHandler<
        APIGatewayV2HTTPEvent,
        APIGatewayV2HTTPResponse> {


    @Override
    public APIGatewayV2HTTPResponse handleRequest(
            APIGatewayV2HTTPEvent request,
            Context context) {

        String name = "World";

        if (request.getQueryStringParameters() != null) {
            name = request.getQueryStringParameters()
                    .getOrDefault("name", "World");
        }

        return APIGatewayV2HTTPResponse.builder()
                .withStatusCode(200)
                .withHeaders(Map.of(
                        "Content-Type", "text/plain"
                ))
                .withBody("Hello " + name)
                .build();
    }
}