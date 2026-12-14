package design_pattrens.observer;

public record LlmCompletedEvent(
        String tenantId, String model, int tokensUsed, long latencyMs
) {
}
