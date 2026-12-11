package aiprovider.anthropic;

import aiprovider.CloudModelProvider.AbstactModelProvider;
import aiprovider.gateway.Gateway;

import java.util.Map;

public class AnthropicModelProvider extends AbstactModelProvider{
    Map<String,Gateway> providerMap;
    public AnthropicModelProvider(String apiKey, int maxToken,
                               Map<String, Gateway> providerMap) {
        super(apiKey, maxToken);
        this.providerMap=providerMap;
    }
    @Override
    public boolean modelCalling(String prompt, String model, int tokens) {
        System.out.println(prompt);
        System.out.println("response generated");
        return true;
    }
}
