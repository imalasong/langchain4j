package org.example.demo02_ai_services;

import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.service.AiServices;
import dev.langchain4j.model.openai.OpenAiChatModel;
import org.example.Consts;

/**
 * Demo 2: AI Services 示例
 * 展示如何定义类型安全的 AI 服务接口
 */
public class AiServicesDemo {

    // 定义 AI 服务接口 - 类型安全的方式
    interface Translator {
        String translate(String text);
    }

    interface Summarizer {
        String summarize(String text);
    }

    interface CodeReviewer {
        String reviewCode(String code);
    }

    public static void main(String[] args) {
        ChatModel model = OpenAiChatModel.builder()
                .apiKey(Consts.DeepSeekKey)
                .baseUrl("https://api.deepseek.com")
                .modelName("deepseek-chat")
                .build();

        // 创建翻译服务
        Translator translator = AiServices.builder(Translator.class)
                .chatModel(model)
                .systemMessageProvider(ctx -> "你是一个专业的中英翻译助手，只返回翻译结果")
                .build();

        // 创建总结服务
        Summarizer summarizer = AiServices.builder(Summarizer.class)
                .chatModel(model)
                .systemMessageProvider(ctx -> "请用 3 个要点总结以下内容")
                .build();

        // 创建代码审查服务
        CodeReviewer codeReviewer = AiServices.builder(CodeReviewer.class)
                .chatModel(model)
                .systemMessageProvider(ctx -> "你是一个资深代码审查员，指出潜在问题和改进建议")
                .build();

        // 使用服务
        System.out.println("=== 翻译示例 ===");
        String translated = translator.translate("Hello, welcome to use our AI service!");
        System.out.println("翻译结果：" + translated);

        System.out.println("\n=== 总结示例 ===");
        String article = "Java 是一种广泛使用的面向对象编程语言，由 Sun Microsystems 于 1995 年发布。 Java 的主要特点包括平台无关性、面向对象、简单易学、安全性高、多线程支持等。 Java 应用于 Web 开发、移动应用（Android）、企业级应用、大数据技术等多个领域。 Java 的一次编写，到处运行理念使其成为最受欢迎的编程语言之一。 ";
        String summary = summarizer.summarize(article);
        System.out.println("总结结果：" + summary);

        System.out.println("\n=== 代码审查示例 ===");
        String code = "public class User { public String name; public String password;} ";
        String review = codeReviewer.reviewCode(code);
        System.out.println("审查意见：" + review);
    }
}
