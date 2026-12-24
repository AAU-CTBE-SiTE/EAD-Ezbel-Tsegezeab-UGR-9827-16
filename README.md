# Spring AI Lab 10 – AI Chat Assistant

## 1. Project Overview

This project demonstrates the integration of Spring AI with a locally running Large Language Model (LLM) using Ollama.

The application provides a web-based AI chat assistant powered by the Llama 3.2 model. Users can communicate with the AI through a simple chat interface, maintain conversation history, and start new conversations.

## 2. Technologies Used

- **Java 21** – Programming language.
- **Spring Boot 4.2.1** – Backend application framework.
- **Spring AI 2.1.1** – AI integration framework.
- **Ollama** – Runs the AI model locally.
- **Llama 3.2 (3B)** – Language model used for generating responses.
- **Maven** – Project dependency and build management.
- **HTML, CSS, JavaScript** – Frontend chat interface.

## 3. Main Features

### AI Chat Assistant
Users can send messages through a web-based chat interface and receive AI-generated responses.

### Conversation Memory
The application maintains conversation history using an in-memory data structure. This allows the AI to remember previous messages within the same conversation.

### Separate Conversations
Each conversation is assigned a unique conversation ID. This keeps different chat sessions independent.

### New Chat
Users can start a new conversation using the New Chat button.

### Conversation Deletion
When a new chat is started, the previous conversation can be deleted from the backend through a DELETE API endpoint.

## 4. Prerequisites

Before running the application, make sure you have:

- JDK 21 installed.
- Maven installed.
- Ollama installed.
- Llama 3.2 model downloaded.

Download the model using:

```bash
ollama pull llama3.2:3b
```
## 5. Spring AI Core Concepts

### 5.1 ChatModel

ChatModel is an interface in Spring AI that provides a standard way to interact with AI chat models. It allows applications to send prompts and receive AI-generated responses independently of a specific AI provider.

### 5.2 OllamaChatModel

OllamaChatModel is an implementation of the ChatModel interface that communicates with AI models running through Ollama. In this project, it connects Spring AI with the locally running Llama 3.2 model.

### 5.3 ChatClient

ChatClient is a higher-level API in Spring AI that simplifies interaction with AI models. It provides a fluent API for creating prompts, sending messages, and receiving responses.

### 5.4 Spring Boot Auto-configuration

Spring Boot auto-configuration automatically configures application components based on the dependencies and configuration properties available in the project. In this application, the Spring AI Ollama starter provides the necessary configuration and beans, including ChatClient.Builder.

This allows the application to inject the required components through constructors without manually configuring everything.

## 6. How to Run the Application

### Step 1: Start Ollama

Make sure Ollama is running on your computer.

### Step 2: Open the Project

Open the project in IntelliJ IDEA or a terminal.

### Step 3: Run the Spring Boot Application

Execute:

```bash
mvn spring-boot:run
```

### Step 4: Open the Chat Interface

Open your browser and navigate to:

```text
http://localhost:8081
```

You can now interact with the AI assistant.

## 7. Postman API Testing

The REST API was tested successfully using Postman.

### Postman Test Screenshot

![Successful Postman API Test](screenshot/postman-chat-test.png)
## 8. Conclusion

This project demonstrates how Spring AI can be integrated with a locally running language model to develop an AI-powered chat application.

It demonstrates AI model integration, prompt handling, conversation memory, REST API development, and frontend-backend communication.