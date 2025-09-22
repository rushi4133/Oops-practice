public class Motorcycle extends Vehicle {

    private boolean hasSidecar;

    public boolean getHasSidecar() {
        return hasSidecar;
    }

    public void setHasSidecar(boolean hasSidecar) {
        this.hasSidecar = hasSidecar;
    }

    @Override
    public void drive() {
        System.out.println("The motorcycle is driving.");
    }
}