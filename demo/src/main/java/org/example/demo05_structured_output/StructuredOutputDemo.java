package org.example.demo05_structured_output;

import com.alibaba.fastjson.JSON;
import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.openai.OpenAiChatModel;
import dev.langchain4j.service.AiServices;
import dev.langchain4j.service.output.ServiceOutputParser;
import org.example.Consts;

import java.util.List;
import java.util.Map;

/**
 * Demo 5: 结构化输出示例
 * 展示如何让 AI 返回 JSON 格式数据
 */
public class StructuredOutputDemo {

    // 定义数据结构
    static class Person {
        public String name;
        public int age;
        public String email;
        public List<String> hobbies;
    }

    static class ProductReview {
        public String productName;
        public int rating;  // 1-5 分
        public String pros;
        public String cons;
        public String summary;
    }

    interface DataExtractor {
        Person extractPersonInfo(String text);
        ProductReview extractReview(String reviewText);
    }

    interface JsonGenerator {
        String generateJson(String description);
    }

    public static void main(String[] args) {
        ChatModel model = OpenAiChatModel.builder()
                .apiKey(Consts.DeepSeekKey)
                .baseUrl("https://api.deepseek.com")
                .modelName("deepseek-chat")
                .temperature(0.3)
                .build();

        DataExtractor extractor = AiServices.builder(DataExtractor.class)
                .chatModel(model)
                .build();

        JsonGenerator jsonGenerator = AiServices.builder(JsonGenerator.class)
                .chatModel(model)
                .build();

        // 示例 1: 从文本中提取结构化信息
        System.out.println("=== 提取人员信息 ===");
        String text = "这位用户叫李明，今年 28 岁，邮箱是 liming@example.com。 他平时喜欢打篮球、游泳和阅读技术书籍。 ";
        Person person = extractor.extractPersonInfo(text);
        System.out.println("提取结果:");
        System.out.println("  姓名：" + person.name);
        System.out.println("  年龄：" + person.age);
        System.out.println("  邮箱：" + person.email);
        System.out.println("  爱好：" + person.hobbies);

        // 示例 2: 提取产品评论
        System.out.println("\n=== 提取产品评论 ===");
        String reviewText = "这款无线鼠标真的很不错！外观设计简洁大方，握感舒适。 续航能力强，充一次电能用一个月。DPI 调节很精准，适合办公和游戏。 不过蓝牙连接偶尔会断开，而且价格有点贵。 总体来说是一款值得推荐的产品，我给 4 星好评。";
        ProductReview review = extractor.extractReview(reviewText);
        System.out.println("产品名称：" + review.productName);
        System.out.println("评分：" + review.rating + "/5");
        System.out.println("优点：" + review.pros);
        System.out.println("缺点：" + review.cons);
        System.out.println("总结：" + review.summary);

        // 示例 3: 生成 JSON 格式数据
        System.out.println("\n=== 生成 JSON 数据 ===");
        String jsonOutput = jsonGenerator.generateJson(
            "生成一个包含 3 个用户的 JSON 数组，每个用户包含 id、name、email 字段"
        );
        System.out.println("生成的 JSON:");
        System.out.println(jsonOutput);
    }
}
