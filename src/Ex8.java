public class Ex8 {
    public static void main() {
        Pufuleti pachet1 = new Pufuleti("Cristinel");
        Pufuleti pachet2 = new Pufuleti("Cristinuta");
        Truck truck = new Truck();
        truck.loadTruck(pachet1);
        truck.loadTruck(pachet2);

        truck.destination(pachet1);
        truck.destination(pachet2);

    }
}
