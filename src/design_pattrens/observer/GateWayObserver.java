package design_pattrens.observer;

public interface GateWayObserver {

    void onLlmCompletion(LlmCompletedEvent event);
}
