package org.example.demo04_memory;

import com.sun.org.apache.bcel.internal.Const;
import dev.langchain4j.data.message.ChatMessage;
import dev.langchain4j.memory.chat.MessageWindowChatMemory;
import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.openai.OpenAiChatModel;
import dev.langchain4j.service.AiServices;
import org.example.Consts;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

/**
 * Demo 4: 带记忆的对话示例
 * 展示如何让 AI 记住之前的对话内容
 */
public class ChatWithMemoryDemo {

    interface ChatBot {
        String chat(String userMessage);
    }

    public static void main(String[] args) {
        ChatModel model = OpenAiChatModel.builder()
                .apiKey(Consts.DeepSeekKey)
                .baseUrl("https://api.deepseek.com")
                .modelName("deepseek-chat")
                .build();

        // 创建聊天记忆 - 保留最近 10 条消息
        MessageWindowChatMemory chatMemory = MessageWindowChatMemory.withMaxMessages(10);

        // 创建带记忆的 AI 助手
        ChatBot chatBot = AiServices.builder(ChatBot.class)
                .chatModel(model)
                .chatMemory(chatMemory)
                .systemMessageProvider(ctx -> "你是一个友好的聊天机器人，记住用户的信息")
                .build();

        System.out.println("=== 带记忆的对话演示 ===");
        System.out.println("输入 'quit' 退出对话\n");

        Scanner scanner = new Scanner(System.in);

        // 多轮对话演示
        String[] demoQuestions = {
            "你好，我叫张三",
            "我今年 25 岁",
            "我喜欢编程和打篮球",
            "还记得我叫什么名字吗？",
            "我今年多大了？",
            "我的兴趣爱好是什么？"
        };

        // 自动演示
        System.out.println("--- 自动演示 ---");
        for (String question : demoQuestions) {
            System.out.println("用户：" + question);
            String response = chatBot.chat(question);
            System.out.println("AI: " + response);
            System.out.println();
        }

        // 交互式对话
        System.out.println("--- 现在你可以和我对话 ---");
        while (true) {
            System.out.print("你：");
            String input = scanner.nextLine();
            if ("quit".equalsIgnoreCase(input)) {
                break;
            }
            String response = chatBot.chat(input);
            System.out.println("AI: " + response);
        }

        scanner.close();
    }
}
