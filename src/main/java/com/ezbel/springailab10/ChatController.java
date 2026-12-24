package com.ezbel.springailab10;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class ChatController {

    private final ChatService chatService;

    // Constructor injection
    public ChatController(ChatService chatService) {
        this.chatService = chatService;
    }

    @GetMapping("/chat")
    public String chat(@RequestParam String message) {
        return chatService.chat(message);
    }

    @PostMapping("/chat")
    public ResponseEntity<ChatResponse> chatPost(
            @RequestBody ChatRequest request) {

        if (request.message() == null || request.message().isBlank()) {
            return ResponseEntity.badRequest().build();
        }

        ChatResponse response = chatService.chatWithHistory(request);

        return ResponseEntity.ok(response);
    }

    @GetMapping("/health")
    public String health() {
        return "Spring AI Lab 10 application is running!";
    }

    @DeleteMapping("/chat/{conversationId}")
    public ResponseEntity<String> clearConversation(
            @PathVariable String conversationId) {

        chatService.clearConversation(conversationId);

        return ResponseEntity.ok("Conversation cleared successfully.");
    }
}