package com.aiautomation.demo.dto;

public class GeneratedFile {

    private String filename;
    private String content;
    private String language = "text";

    public GeneratedFile() {
    }

    public GeneratedFile(String filename, String content, String language) {
        this.filename = filename;
        this.content = content;
        this.language = language;
    }

    public String getFilename() {
        return filename;
    }

    public void setFilename(String filename) {
        this.filename = filename;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getLanguage() {
        return language;
    }

    public void setLanguage(String language) {
        this.language = language;
    }
}
