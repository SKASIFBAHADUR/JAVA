package design_pattrens.strategy;

public record ModelCandidate(
        String name,
        double costPer1kToken,
        int latencyMs)
{
}
