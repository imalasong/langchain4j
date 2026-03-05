package org.example.demo03_tools;

import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.service.AiServices;
import dev.langchain4j.model.openai.OpenAiChatModel;

/**
 * Demo 3: 多工具调用示例
 * 展示 AI 如何自主选择调用哪个工具
 */
public class ToolsDemo {

    interface MathAssistant {
        String chat(String userMessage);
    }

    public static void main(String[] args) {
        ChatModel model = OpenAiChatModel.builder()
                .apiKey(System.getenv("DEEPSEEK_API_KEY"))
                .baseUrl("https://api.deepseek.com")
                .modelName("deepseek-chat")
                .temperature(0.3)  // 工具调用需要更精确，降低温度
                .build();

        // 创建 AI 助手，注入计算器工具
        MathAssistant assistant = AiServices.builder(MathAssistant.class)
                .chatModel(model)
                .tools(new CalculatorTool())
                .systemMessageProvider(ctx -> "你是一个数学助手，使用提供的工具进行计算")
                .build();

        // 测试不同的计算请求
        String[] questions = {
            "计算 25 + 17 等于多少？",
            "100 减去 37 是多少？",
            "15 乘以 8 的结果是什么？",
            "256 除以 16 等于几？",
            "先计算 10+5，然后把结果乘以 3"
        };

        for (String question : questions) {
            System.out.println("\n=== 问题 ===");
            System.out.println("用户：" + question);
            String response = assistant.chat(question);
            System.out.println("AI: " + response);
        }
    }
}
