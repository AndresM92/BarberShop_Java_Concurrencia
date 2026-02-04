import java.util.LinkedList;
import java.util.Queue;

public class BarberShop {

    private static final int num_barbers = 3;
    private static final int num_customers = 10;

    private Queue<Customer> qCustomers = new LinkedList<>();
    Object lock = new Object();
    private Thread[] barbers;

    public BarberShop(){
        barbers= new Thread[num_barbers];
        for (int i=0; i<num_barbers; i++){
            barbers[i] = new Thread(new Barber(this, "Barber" + (i+1)));
        }
    }

    public void addCustomer(Customer customer) {
        synchronized (lock) {
            qCustomers.offer(customer);
            lock.notify();
        }
    }

    public Customer getCustomer() throws InterruptedException {
        synchronized (lock) {
            while (qCustomers.isEmpty()){
                lock.wait();
            }
        }
        return qCustomers.poll();
    }

    public void start(){
        for (Thread barber:barbers){
            barber.start();
        }
        for (int i=1; i<=num_customers; i++){
            Customer customer = new Customer("Customer "+ i);
            addCustomer(customer);
        }
    }
}
