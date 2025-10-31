package com.ai.weather.tool;

import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.Map;

@Slf4j
@Service
public class WeatherTool {

    private final RestClient restClient;
    @Value("${app.weather.api-key}")
    private String weatherApiKey;

    public WeatherTool(RestClient restClient) {
        this.restClient = restClient;
    }

    @Tool(description = "Get weather information of given city.")
    public String getWeather(
            @ToolParam(description = "city of which we want to get weather information")
            String city
    ){
        log.info("Get weather information of the city, {}",city);

        Map<String, Object> response = restClient.get()
                .uri(
                        uriBuilder -> uriBuilder
                                .path("/current.json")
                                .queryParam("key", weatherApiKey)
                                .queryParam("q", city)
                                .build()
                )
                .retrieve()
                .body(new ParameterizedTypeReference<Map<String, Object>>() {
                });

        return response.toString();
    }
}
