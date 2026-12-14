package design_pattrens.builder;

public class LlmConfig {

    private final String model;

    private final  String message;

    private final double temperature;

    private final double top_k;

    private final int top_p;

    private final int maxCompletionToken;

    private final int maxToken;


    private LlmConfig(Builder bUilder){
            this.model=bUilder.model;
            this.message=bUilder.message;
            this.temperature=bUilder.temperature;
            this.top_k=bUilder.top_k;
            this.top_p=bUilder.top_p;
            this.maxCompletionToken=bUilder.maxCompletionToken;
            this.maxToken=bUilder.maxToken;
    }

    public String getModel() {
        return model;
    }

    public String getMessage() {
        return message;
    }

    public double getTemperature() {
        return temperature;
    }

    public double getTop_k() {
        return top_k;
    }

    public int getTop_p() {
        return top_p;
    }

    public int getMaxCompletionToken() {
        return maxCompletionToken;
    }

    public int getMaxToken() {
        return maxToken;
    }

    public static class Builder{

        private String model;

        private String message;

        private double temperature;

        private double top_k;

        private int top_p;

        private int maxCompletionToken;

        private int maxToken;


        public Builder(String model, String message){
            if((model == null || model.isBlank()) || (message == null || message.isBlank())){
                throw  new IllegalArgumentException("model and message cannot be unspecified");
            }
            this.model = model;
            this.message = message;
        }
        public Builder temparature(double temperature) {

            if(temperature < 0.0 || temperature > 1.0){
                throw new IllegalArgumentException("temparature must be in between 0.0 - 1.0");
            }
            this.temperature = temperature;
            return this;
        }

        public Builder top_k(double top_k){
            this.top_k=top_k;
            return this;
        }

        public Builder top_p(int top_p){
            this.top_p=top_p;
            return this;
        }

        public Builder maxCompletionTOken(int maxToken){
            this.maxCompletionToken=maxToken;
            return this;
        }

        public Builder maxTOken(int maxToken){
            this.maxToken=maxToken;
            return this;
        }

        public LlmConfig build(){
            return new LlmConfig(this);
        }
    }
}
