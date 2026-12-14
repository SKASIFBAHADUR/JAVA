package design_pattrens.builder;

public class main {
    public static void main(String[] args) {

        LlmConfig llmConfig = new LlmConfig.Builder("openai astra","expalin ai engineering").temparature(0.8)
                .maxCompletionTOken(20).build();

        System.out.println(llmConfig.getMessage());
        System.out.println(llmConfig.getModel());
    }
}
