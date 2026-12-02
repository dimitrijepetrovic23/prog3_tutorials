package labs5;

import java.util.ArrayList;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

public class Storage {
    private final ArrayList<Integer> ids = new ArrayList<>();
    private final ReadWriteLock rwLock = new ReentrantReadWriteLock();
    private final Lock readLock = rwLock.readLock();
    private final Lock writeLock = rwLock.writeLock();

    public void insert(int ticketId){
        writeLock.lock();
        try{
            Thread.sleep(5);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        ids.add(ticketId);
        writeLock.unlock();
    }
    public boolean exists(int ticketId){
        readLock.lock();
        try{
            Thread.sleep(5);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        boolean contains = ids.contains(ticketId);
        readLock.unlock();
        return contains;
    }
    public void remove(int ticketId){
        writeLock.lock();
        try{
            Thread.sleep(5);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        int index = ids.indexOf(ticketId);
        if (index == -1) {
            writeLock.unlock();
            return;
        }
        ids.remove(index);
        writeLock.unlock();
    }
}
