package design_pattrens.abstractfactory;

import design_pattrens.abstractfactory.AIProvider;
import design_pattrens.abstractfactory.ChatModel;
import design_pattrens.abstractfactory.EmbeddingModel;


public class OllamaProviderFactory implements AIProvider {
    @Override
    public ChatModel createChatModel() {
        return new ChatModel() {
            @Override
            public String generate(String prompt) {
                return "olama chat model";
            }
        };
    }

    @Override
    public EmbeddingModel createEmbeddingModel() {
        return new EmbeddingModel() {
            @Override
            public int getDimenssion() {
                return 786;
            }
        };
    }
}