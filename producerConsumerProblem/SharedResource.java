package producerConsumerProblem;

import java.util.ArrayList;
import java.util.List;

public class SharedResource {

    private final Integer CAPACITY = 2;
    List<Integer> sharedList = new ArrayList<>(CAPACITY);

    public synchronized void addItemIntoList(int item) {
        System.out.println("Adding item: " + item + " into list by "+ Thread.currentThread().getName());
        try {
            while (sharedList.size() == CAPACITY) {
                System.out.println("Waiting for list to be empty");
                wait();
            }
        }
        catch (InterruptedException e) {
            e.printStackTrace();
        }
        sharedList.add(item);
        notifyAll();
        System.out.println("Added item into list: " + item + " by "+ Thread.currentThread().getName());
    }

    public synchronized void removeItemFromList() {
        System.out.println("Removing item from list by "+ Thread.currentThread().getName());
        try {
            while (sharedList.size() == 0) {
                System.out.println("Waiting for list to be with atleast one item");
                wait();
            }
        }
        catch (InterruptedException e) {
            e.printStackTrace();
        }
        int data = sharedList.remove(0);
        notifyAll();
        System.out.println("Removed item from list: " + data + " by "+ Thread.currentThread().getName());
    }
}
