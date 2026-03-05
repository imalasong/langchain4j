package org.example;

import dev.langchain4j.agent.tool.Tool;

import java.nio.file.Files;
import java.nio.file.Paths;

public class FileSystemTools {

    @Tool("读取指定路径文件的内容")
    public String readFile(String path) {
        try {
            System.out.println("--- AI 正在调用工具读取文件: " + path + " ---");
            return new String(Files.readAllBytes(Paths.get(path)));
        } catch (Exception e) {
            return "错误: 无法读取文件 - " + e.getMessage();
        }
    }




}