package design_pattrens.strategy;

import java.util.List;

public class LowestLatencyStrategy implements RoutingStrategy{

    @Override
    public ModelCandidate selectMdoel(List<ModelCandidate> candidates) {
        if (candidates!=null && candidates.isEmpty()){
            throw new IllegalArgumentException(" candidates cannot be empty");
        }

        double lowLatency = Integer.MAX_VALUE;
        ModelCandidate modelCandidate=null;
        for(ModelCandidate candidate : candidates){
            if(candidate.latencyMs() < lowLatency){
                lowLatency = candidate.latencyMs();
                modelCandidate=candidate;
            }
        }
        return modelCandidate;
    }
}
