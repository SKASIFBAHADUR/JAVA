package design_pattrens.strategy;

import java.util.List;

public interface RoutingStrategy {

        ModelCandidate selectMdoel(List<ModelCandidate> candidates);

}
