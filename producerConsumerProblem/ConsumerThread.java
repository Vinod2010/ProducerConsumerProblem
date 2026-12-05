package producerConsumerProblem;

public class ConsumerThread implements Runnable {
    private SharedResource sharedResource;

    ConsumerThread(SharedResource sharedResource) {
        this.sharedResource = sharedResource;
    }

    @Override
    public void run() {
        sharedResource.removeItemFromList();
        sharedResource.removeItemFromList();
        sharedResource.removeItemFromList();
        sharedResource.removeItemFromList();
        sharedResource.removeItemFromList();
    }
}
