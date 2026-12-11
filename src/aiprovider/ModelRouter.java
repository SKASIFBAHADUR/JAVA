package aiprovider;

import aiprovider.CloudModelProvider.AbstactModelProvider;
import aiprovider.gateway.Gateway;

import java.util.Map;

public class ModelRouter {

    public boolean router(String prompt, int token, Map<String, Gateway> providerMap, String model){

        Gateway modelProvider = providerMap.get(model.toUpperCase());

        return modelProvider.processRequest(prompt,model,token);
    }
}
