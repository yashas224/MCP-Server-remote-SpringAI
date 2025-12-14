package com.mcpserver.remote.trial.tool;

import com.mcpserver.remote.trial.service.WeatherService;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Component;

@Component
@AllArgsConstructor
@Slf4j
public class WeatherTool {
  private WeatherService weatherService;

  @Tool(description = "Get Current Weather for a city")
  public String getCurrentWeatherForCity(@ToolParam(description = "City Name") String city) {
    log.info("Inside tool {}", "getCurrentWeatherForCity");
    String response = weatherService.getCurrentWeatherStatus(city);
    log.info("getCurrentWeatherForCity tool Response {}", response);
    return response;
  }
}
