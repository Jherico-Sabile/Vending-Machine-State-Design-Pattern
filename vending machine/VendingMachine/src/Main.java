public class Main {
    public static void main(String[] args) {

        VendingMachine machine = new VendingMachine(5);

        System.out.println("Purchase");
        machine.selectItem("Coke");
        machine.insertCoin(20);
        machine.dispenseItem();

        System.out.println("Try inserting coin first");
        machine.insertCoin(10);

        System.out.println("Out of Order");
        machine.setOutOfOrder();
        machine.selectItem("Pepsi");
        machine.insertCoin(20);
        machine.dispenseItem();
    }
}