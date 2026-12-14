package design_pattrens.observer;

import aiprovider.gateway.Gateway;

import java.util.ArrayList;
import java.util.List;

public class GatewayEventPublisher {

    private final List<GateWayObserver> observers = new ArrayList<>();

    public void subscribe(GateWayObserver observer){
        observers.add(observer);
    }
    public void unsubscribe(GateWayObserver observer){
        observers.remove(observer);
    }
    public void publish(LlmCompletedEvent event){
        for (GateWayObserver observer:observers){
            observer.onLlmCompletion(event);
        }
    }

}
