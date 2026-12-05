package producerConsumerProblem;

import java.util.List;

public class ProducerThread implements Runnable{

        private SharedResource sharedResource;

        ProducerThread(SharedResource sharedResource) {
            this.sharedResource = sharedResource;
        }

        @Override
        public void run() {
                sharedResource.addItemIntoList(20);
                sharedResource.addItemIntoList(30);
                sharedResource.addItemIntoList(40);
                sharedResource.addItemIntoList(50);
                sharedResource.addItemIntoList(60);
        }
}
