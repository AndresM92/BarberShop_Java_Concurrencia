import java.util.Random;

public class Barber implements Runnable {

    private final BarberShop barberShop;
    private final String name;

    public Barber(BarberShop barberShop, String name) {
        this.barberShop = barberShop;
        this.name = name;
    }

    @Override
    public void run() {
        Random random = new Random();

        try{
            while (true) {
                Customer customer = barberShop.getCustomer();
                System.out.println(name + " start attending to " + customer.getName());
                int timeAttention = random.nextInt(10) + 1;
                Thread.sleep(timeAttention * 1000);
                System.out.println(name + " finish to attend to " + customer.getName() + " en "+ timeAttention + " seconds.");

            }
        }catch(InterruptedException e){
            throw new RuntimeException(e);
        }
    }
}
