package org.example.demo06_comprehensive;

import dev.langchain4j.agent.tool.Tool;
import dev.langchain4j.memory.ChatMemory;
import dev.langchain4j.memory.chat.MessageWindowChatMemory;
import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.openai.OpenAiChatModel;
import dev.langchain4j.service.AiServices;
import org.example.Consts;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Demo 6: 综合演示 - 个人 AI 助手
 * 整合工具调用、记忆、RAG 等功能
 */
public class PersonalAssistantDemo {

    // 自定义工具：待办事项管理
    static class TodoManager {
        private final Map<String, Boolean> todos = new HashMap<>();

        @Tool("添加待办事项")
        public String addTodo(String task) {
            todos.put(task, false);
            return "已添加待办：" + task;
        }

        @Tool("完成待办事项")
        public String completeTodo(String task) {
            if (todos.containsKey(task)) {
                todos.put(task, true);
                return "已完成：" + task;
            }
            return "未找到该待办事项";
        }

        @Tool("列出所有待办事项")
        public String listTodos() {
            if (todos.isEmpty()) {
                return "暂无待办事项";
            }
            StringBuilder sb = new StringBuilder("待办事项列表:\n");
            for (Map.Entry<String, Boolean> entry : todos.entrySet()) {
                sb.append(entry.getValue() ? "[√]" : "[ ]").append(" ").append(entry.getKey()).append("\n");
            }
            return sb.toString();
        }
    }

    interface Assistant {
        String chat(String userMessage);
    }

    public static void main(String[] args) {
        // 1. 创建模型
        ChatModel model = OpenAiChatModel.builder()
                .apiKey(Consts.DeepSeekKey)
                .baseUrl("https://api.deepseek.com")
                .modelName("deepseek-chat")
                .temperature(0.7)
                .build();

        // 2. 创建聊天记忆
        ChatMemory chatMemory = MessageWindowChatMemory.withMaxMessages(20);

        // 3. 创建 AI 助手
        Assistant assistant = AiServices.builder(Assistant.class)
                .chatModel(model)
                .chatMemory(chatMemory)
                .tools(new TodoManager())
                .systemMessageProvider(ctx -> "你是一个个人 AI 助手，可以帮助用户： - 回答各种问题 - 管理待办事项（添加、完成、列出） - 记住用户的偏好和信息 请友好、简洁地回复用户。 ")
                .build();

        // 4. 演示场景
        System.out.println("=== 个人 AI 助手演示 ===\n");

        // 场景 1: 打招呼并记住用户信息
        System.out.println("--- 场景 1: 认识用户 ---");
        String response = assistant.chat("你好，我叫王五，是一名软件工程师");
        System.out.println("用户：你好，我叫王五，是一名软件工程师");
        System.out.println("AI: " + response + "\n");

        // 场景 2: 添加待办事项
        System.out.println("--- 场景 2: 管理待办 ---");
        response = assistant.chat("帮我添加一个待办：明天上午 10 点开会");
        System.out.println("用户：帮我添加一个待办：明天上午 10 点开会");
        System.out.println("AI: " + response);

        response = assistant.chat("再添加一个：下午 3 点提交项目报告");
        System.out.println("用户：再添加一个：下午 3 点提交项目报告");
        System.out.println("AI: " + response);

        response = assistant.chat("查看我的待办事项");
        System.out.println("用户：查看我的待办事项");
        System.out.println("AI: " + response + "\n");

        // 场景 3: 多轮对话测试记忆
        System.out.println("--- 场景 3: 记忆测试 ---");
        response = assistant.chat("我是做什么工作的？");
        System.out.println("用户：我是做什么工作的？");
        System.out.println("AI: " + response);

        response = assistant.chat("我叫什么名字？");
        System.out.println("用户：我叫什么名字？");
        System.out.println("AI: " + response + "\n");

        // 场景 4: 完成待办
        System.out.println("--- 场景 4: 完成待办 ---");
        response = assistant.chat("会议已经开完了，帮我标记为完成");
        System.out.println("用户：会议已经开完了，帮我标记为完成");
        System.out.println("AI: " + response);

        response = assistant.chat("现在的待办事项有哪些？");
        System.out.println("用户：现在的待办事项有哪些？");
        System.out.println("AI: " + response + "\n");

        System.out.println("=== 演示结束 ===");
        System.out.println("提示：可以运行 ChatWithMemoryDemo 进行交互式对话");
    }
}
