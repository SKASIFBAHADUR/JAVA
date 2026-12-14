    package design_pattrens.observer;

    public class main {

        public static void main(String[] args) {

            LlmCompletedEvent llmCompletedEvent = new LlmCompletedEvent("53535534","astrra",553,203);

            BillingObserver billingObserver = new BillingObserver();
            latency latency = new latency();

            GatewayEventPublisher gatewayEventPublisher = new GatewayEventPublisher();
            gatewayEventPublisher.subscribe(billingObserver);
            gatewayEventPublisher.subscribe(latency);

            gatewayEventPublisher.publish(llmCompletedEvent);
        }
    }
