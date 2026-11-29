package com.estudos.ai.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "app.prompts")
public record PromptProperties(
        String ragSystem,
        String ragUserTemplate
) {
}