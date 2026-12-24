package com.ezbel.springailab10;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.messages.AssistantMessage;
import org.springframework.ai.chat.messages.Message;
import org.springframework.ai.chat.messages.UserMessage;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class ChatService {

    private final ChatClient chatClient;

    private final ConcurrentHashMap<String, List<Message>> conversations =
            new ConcurrentHashMap<>();

    // Constructor injection
    public ChatService(ChatClient.Builder chatClientBuilder) {
        this.chatClient = chatClientBuilder.build();
    }

    // Simple chat without conversation history
    public String chat(String message) {
        return chatClient.prompt()
                .user(message)
                .call()
                .content();
    }

    // Chat with conversation memory
    public ChatResponse chatWithHistory(ChatRequest request) {

        String conversationId = request.conversationId();

        if (conversationId == null || conversationId.isBlank()) {
            conversationId = UUID.randomUUID().toString();
        }

        List<Message> history = conversations.computeIfAbsent(
                conversationId,
                id -> new ArrayList<>()
        );

        synchronized (history) {

            history.add(new UserMessage(request.message()));

            String aiResponse = chatClient.prompt()
                    .messages(history.toArray(new Message[0]))
                    .call()
                    .content();

            history.add(new AssistantMessage(aiResponse));

            return new ChatResponse(
                    conversationId,
                    request.message(),
                    aiResponse
            );
        }
    }

    // Delete conversation history
    public void clearConversation(String conversationId) {
        conversations.remove(conversationId);
    }
}