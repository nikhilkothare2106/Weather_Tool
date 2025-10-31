package com.ai.weather.service;

import com.ai.weather.tool.DateTimeTool;
import com.ai.weather.tool.WeatherTool;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
public class ChatService {

    private final ChatClient chatClient;
    private final DateTimeTool dateTimeTool;
    private final WeatherTool weatherTool;

    public ChatService(ChatClient chatClient, DateTimeTool dateTimeTool, WeatherTool weatherTool) {
        this.chatClient = chatClient;
        this.dateTimeTool = dateTimeTool;
        this.weatherTool = weatherTool;
    }

    public String chat(String q){
        return chatClient
                .prompt()
                .tools(dateTimeTool,weatherTool)
                .user(q)
                .call()
                .content();
    }
}
