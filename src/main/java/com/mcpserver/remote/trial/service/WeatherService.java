package com.mcpserver.remote.trial.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

@Service
public class WeatherService {
  private final RestClient restClient;

  @Value("${Weather-Api-Key}")
  String weatherApiKey;

  public WeatherService(RestClient.Builder restClientBuilder) {
    this.restClient = restClientBuilder.baseUrl("http://api.weatherapi.com/v1").build();
  }

  public String getCurrentWeatherStatus(String city) {
    return restClient
       .get()
       .uri(uriBuilder ->
          uriBuilder.path("/current.json")
             .queryParam("key", weatherApiKey)
             .queryParam("q", city)
             .build())
       .accept(MediaType.valueOf(MediaType.APPLICATION_JSON_VALUE))
       .retrieve()
       .toEntity(String.class)
       .getBody();
  }
}
