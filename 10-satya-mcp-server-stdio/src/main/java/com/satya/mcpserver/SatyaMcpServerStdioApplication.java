package com.satya.mcpserver;

import org.springframework.ai.support.ToolCallbacks;
import org.springframework.ai.tool.ToolCallback;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.List;

@SpringBootApplication
public class SatyaMcpServerStdioApplication {

	public static void main(String[] args) {
		SpringApplication.run(SatyaMcpServerStdioApplication.class, args);
	}

	@Bean
	public List<ToolCallback> toolCallbacks(VideoTools videoTools) {
		return List.of(ToolCallbacks.from(videoTools));
	}

}
