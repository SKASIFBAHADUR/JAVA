package design_pattrens.abstractfactory;

public class main {
    public static void main(String[] args) {

        Rag rag = new Rag(new OpenAiProviderFactory());

        rag.answer("which model it is and what are dims");
    }
}
