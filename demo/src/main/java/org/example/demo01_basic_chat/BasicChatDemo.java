package org.example.demo01_basic_chat;

import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.openai.OpenAiChatModel;

/**
 * Demo 1: 基础对话示例
 * 展示最简单的 AI 对话调用
 */
public class BasicChatDemo {

    public static void main(String[] args) {
        // 创建聊天模型
        ChatModel model = OpenAiChatModel.builder()
                .apiKey(System.getenv("DEEPSEEK_API_KEY"))  // 建议从环境变量读取
                .baseUrl("https://api.deepseek.com")
                .modelName("deepseek-chat")
                .temperature(0.7)  // 创意程度 0-1，越高越有创意
                .build();

        // 发送消息
        String userMessage = "用一句话解释什么是人工智能？";
        String response = model.chat(userMessage);

        System.out.println("用户：" + userMessage);
        System.out.println("AI: " + response);
    }
}
