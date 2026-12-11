package aiprovider.localolama;

import aiprovider.CloudModelProvider.AbstactModelProvider;
import aiprovider.anthropic.AnthropicModelProvider;
import aiprovider.gateway.Gateway;

public class LocalOlama extends LocalCppEngine implements Gateway {



    @Override
    public boolean processRequest(String prompt, String model, int maxToken) {
        if(prompt == null || prompt.isBlank()){
            return false;
        }
        return true;
    }
}
