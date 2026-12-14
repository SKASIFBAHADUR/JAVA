package design_pattrens.abstractfactory;

public class Rag {

    private final ChatModel chatModel;
    private final  EmbeddingModel embeddingModel;

    public Rag(AIProvider aiProvider){
        this.chatModel=aiProvider.createChatModel();
        this.embeddingModel=aiProvider.createEmbeddingModel();
    }

    public void answer(String prompt){
        int dims = embeddingModel.getDimenssion();
        System.out.println(chatModel.generate(prompt)+" dimension "+dims);
    }

}
