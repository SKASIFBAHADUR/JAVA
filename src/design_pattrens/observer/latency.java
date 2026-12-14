package design_pattrens.observer;

public class latency implements GateWayObserver{
    @Override
    public void onLlmCompletion(LlmCompletedEvent event) {
        System.out.println("latency spike spoted ");
    }
}
