public class ItemSelectedState implements VendingMachineState {

    private VendingMachine machine;

    public ItemSelectedState(VendingMachine machine) {
        this.machine = machine;
    }

    @Override
    public void selectItem(String item) {
        System.out.println("Item already selected.");
    }

    @Override
    public void insertCoin(double amount) {
        machine.addBalance(amount);
        System.out.println("Inserted: " + amount);
        machine.setState(machine.getDispensingState());
    }

    @Override
    public void dispenseItem() {
        System.out.println("Insert coin first.");
    }

    @Override
    public void setOutOfOrder() {
        machine.setState(machine.getOutOfOrderState());
    }
}