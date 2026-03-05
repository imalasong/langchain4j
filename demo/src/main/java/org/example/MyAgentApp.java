package org.example;

import dev.langchain4j.model.openai.OpenAiChatModel;
import dev.langchain4j.service.AiServices;

public class MyAgentApp {

    // 定义 AI 服务的接口
    interface FileAssistant {
        String chat(String userMessage);
    }

    public static void main(String[] args) {
        // 1. 配置大模型（这里以 OpenAI 为例，填入你的 Key）
        OpenAiChatModel model = OpenAiChatModel.builder()
                .apiKey(Consts.DeepSeekKey)
                .baseUrl("https://api.deepseek.com") // 关键：指向 DeepSeek 的服务器
                .modelName("deepseek-chat")          // 或者使用 "deepseek-reasoner" (R1)
                .logRequests(true)                   // 开启日志，方便观察 Tool Calling 过程
                .logResponses(true)
                .build();

        // 2. 创建 AI 代理，绑定工具
        FileAssistant assistant = AiServices.builder(FileAssistant.class)
                .chatModel(model)
                .tools(new FileSystemTools()) // 注入刚才写的工具
                .build();

        // 3. 开始测试
        String response = assistant.chat("帮我看看 E:\\a.txt 里面写了什么？");
        System.out.println("AI 的回答: " + response);
    }
}
