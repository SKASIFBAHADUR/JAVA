package design_pattrens.abstractfactory;

public interface AIProvider {

    ChatModel createChatModel();

    EmbeddingModel createEmbeddingModel();


}
