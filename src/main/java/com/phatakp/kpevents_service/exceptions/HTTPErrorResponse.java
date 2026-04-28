package com.phatakp.kpevents_service.exceptions;

import lombok.Getter;

import java.util.List;
import java.util.Map;


@Getter
public class HTTPErrorResponse {
    private String message;
    private List<Map<String, String>> generalErrors;

    public static HTTPErrorResponse of(String message, List<Map<String, String>> generalErrors) {
        HTTPErrorResponse response = of(message);
        response.generalErrors = generalErrors;
        return response;
    }

    public static HTTPErrorResponse of(String message) {
        HTTPErrorResponse response = new HTTPErrorResponse();
        response.message = message;
        return response;
    }
}
