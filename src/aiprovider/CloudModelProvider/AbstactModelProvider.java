package aiprovider.CloudModelProvider;

import aiprovider.gateway.Gateway;

public abstract class AbstactModelProvider implements Gateway {

    protected final String apiKey;

    protected final int maxToken;

    public  AbstactModelProvider(String apiKey, int maxToken){
        if(apiKey == null || apiKey.isBlank()){
            throw  new IllegalArgumentException("wrong api key");
        }

        if(maxToken <=0 ){
            throw new IllegalArgumentException("max token crossed");
        }

        this.apiKey=apiKey;
        this.maxToken=maxToken;
    }

    public final boolean processRequest(String prompt,String model,int maxToken){
        if(!validateRequest(prompt,model,maxToken)){
            return false;
        }

        boolean state = modelCalling(prompt, model, maxToken);

        if(state){
            logTokenusage(prompt, state);
        }

        return state;
    }
    public abstract boolean modelCalling(String prompt, String model, int tokens);

    private boolean validateRequest(String prompt, String model, int maxToken){
        if((prompt == null || prompt.isBlank()) || (model == null || model.isBlank())){
            return  false;
        }

        if(maxToken < prompt.length()){
            return false;
        }
        return true;
    }

    private void  logTokenusage(String prompt, boolean success){
        if(success){
            System.out.println("token consumed"+prompt.length());
        }
    }
}
