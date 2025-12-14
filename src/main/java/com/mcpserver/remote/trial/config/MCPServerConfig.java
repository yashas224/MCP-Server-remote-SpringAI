package com.mcpserver.remote.trial.config;

import com.mcpserver.remote.trial.tool.WeatherTool;
import org.springframework.ai.support.ToolCallbacks;
import org.springframework.ai.tool.ToolCallback;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class MCPServerConfig {

  @Bean
  public List<ToolCallback> weatherTools(WeatherTool weatherTool) {
    return List.of(ToolCallbacks.from(weatherTool));
  }
}
