package design_pattrens.strategy;

import java.util.List;

public class ModelLoadBalancer {

    RoutingStrategy routingStrategy;

    public ModelLoadBalancer(RoutingStrategy routingStrategy) {
        this.routingStrategy = routingStrategy;
    }

    public ModelCandidate route(List<ModelCandidate> candidates){
          return routingStrategy.selectMdoel(candidates);
    }
}
