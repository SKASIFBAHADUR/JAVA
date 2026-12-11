package aiprovider;

import aiprovider.CloudModelProvider.AbstactModelProvider;
import aiprovider.anthropic.AnthropicModelProvider;
import aiprovider.gateway.Gateway;
import aiprovider.localolama.LocalOlama;
import aiprovider.openai.OpenAiModelProvider;

import java.util.HashMap;
import java.util.Map;

public class main {

    public static void main(String[] args) {

        Map<String, Gateway> modelProviderMap = new HashMap<>();
        String openAiApiKey="vf!%fdsdtggd#13344@%FREDSS%#";
        String prompt = "explain java";
        modelProviderMap.put("OPENAI", new OpenAiModelProvider(openAiApiKey, 20, modelProviderMap));
        modelProviderMap.put("ANTHROPIC", new AnthropicModelProvider(openAiApiKey, 20, modelProviderMap));
        modelProviderMap.put("OLAMA", new LocalOlama());
        ModelRouter modelRouter = new ModelRouter();
        modelRouter.router(prompt,200,modelProviderMap,"openai");
        modelRouter.router(prompt,200,modelProviderMap,"ANTHROPIC");
        modelRouter.router(prompt,200,modelProviderMap,"OLAMA");

    }
}
