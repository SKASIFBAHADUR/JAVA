package design_pattrens.strategy;

import java.util.List;

public class mian {
    public static void main(String[] args) {
        ModelCandidate gpt4o = new ModelCandidate("GPT-4o", 0.005, 250);

        ModelCandidate claudeSonnet = new ModelCandidate("Claude Sonnet", 0.003, 300);

        ModelCandidate geminiFlash = new ModelCandidate("Gemini Flash", 0.0005, 180);

        ModelCandidate llama = new ModelCandidate("Llama 3.3", 0.0006, 220);

        ModelCandidate deepseek = new ModelCandidate("DeepSeek", 0.0014, 280);

        List<ModelCandidate> candidates = List.of(
                new ModelCandidate("GPT-4o", 0.005, 250),
                new ModelCandidate("Claude Sonnet", 0.003, 300),
                new ModelCandidate("Gemini Flash", 0.0005, 180),
                new ModelCandidate("Llama 3.3", 0.0006, 220),
                new ModelCandidate("DeepSeek", 0.0014, 280)
        );

        RoutingStrategy lowestLatencyStrategy= new LowestLatencyStrategy();

        ModelLoadBalancer modelLoadBalancer = new ModelLoadBalancer(lowestLatencyStrategy);

        ModelCandidate modelCandidate = modelLoadBalancer.route(candidates);
    }
}
