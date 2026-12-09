import java.util.*;
import java.util.concurrent.locks.*;
class Foo {
    private final Lock lock = new ReentrantLock();
    private final Condition cond = lock.newCondition();
    private int step=1;

    public Foo() {
        
    }

    public void first(Runnable printFirst) throws InterruptedException {
        lock.lock();
        try{
            printFirst.run();
            step=2;
            cond.signalAll();
        }finally{
            lock.unlock();
        }  
    }

    public void second(Runnable printSecond) throws InterruptedException {
       lock.lock();
       try{
        while(step<2)
            cond.await();
            printSecond.run();
            step=3;
            cond.signalAll();
        }
        finally{
            lock.unlock();
        }   
    }

    public void third(Runnable printThird) throws InterruptedException {
        lock.lock();

        try{
            while(step<3)cond.await();
            printThird.run();
        }finally{
            lock.unlock();
        }
    }
}