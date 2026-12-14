package design_pattrens.strategy;

import java.util.List;

public class LowestCostStrategy implements RoutingStrategy{
    @Override
    public ModelCandidate selectMdoel(List<ModelCandidate> candidates) {
        if (candidates!=null && candidates.isEmpty()){
            throw new IllegalArgumentException(" candidates cannot be empty");
        }

        double low = Integer.MAX_VALUE;
        ModelCandidate modelCandidate=null;
        for(ModelCandidate candidate : candidates){
            if(candidate.costPer1kToken() < low){
                low = candidate.costPer1kToken();
                modelCandidate=candidate;
            }
        }
        return modelCandidate;
    }
}
