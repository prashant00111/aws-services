package com.messaging.service.manager;

import com.amazonaws.services.lambda.runtime.Context;
import com.amazonaws.services.lambda.runtime.RequestHandler;
import com.amazonaws.services.lambda.runtime.events.APIGatewayProxyResponseEvent;
import com.amazonaws.services.lambda.runtime.events.APIGatewayV2HTTPEvent;

public class HelloWorldHandler implements RequestHandler<APIGatewayV2HTTPEvent, APIGatewayProxyResponseEvent> {

    @Override
    public APIGatewayProxyResponseEvent handleRequest(APIGatewayV2HTTPEvent request, Context context) {
        String name = request.getQueryStringParameters() != null ?
                request.getQueryStringParameters().getOrDefault("name","World") : "world";

        return new APIGatewayProxyResponseEvent().withStatusCode(200).withBody("Hello " + name);
    }
}
