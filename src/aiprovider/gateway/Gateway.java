package aiprovider.gateway;

public interface Gateway {

    boolean processRequest(String prompt,String model,int maxToken);


}
