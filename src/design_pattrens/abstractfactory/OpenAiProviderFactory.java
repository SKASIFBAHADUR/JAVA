package design_pattrens.abstractfactory;

public class OpenAiProviderFactory implements AIProvider{
    @Override
    public ChatModel createChatModel() {
        return new ChatModel() {
            @Override
            public String generate(String prompt) {
                return "open ai chat model";
            }
        };
    }

    @Override
    public EmbeddingModel createEmbeddingModel() {
         return new EmbeddingModel() {
             @Override
             public int getDimenssion() {
                 return 1536;
             }
         };
    }
}
