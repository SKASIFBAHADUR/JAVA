package design_pattrens.observer;

public class BillingObserver implements GateWayObserver{
    @Override
    public void onLlmCompletion(LlmCompletedEvent event) {
        System.out.println("billing for the event"+event+" has been credited to sentinai");
    }
}
