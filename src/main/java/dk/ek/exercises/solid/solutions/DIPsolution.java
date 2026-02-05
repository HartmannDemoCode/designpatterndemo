package dk.ek.exercises.solid.solutions;

public class DIPsolution {
    public static void main(String[] args) {
        Switchable lightBulb = new LightBulb();
        Switchable toaster = new Toaster();
        Switch switch1 = new Switch(lightBulb);
        switch1.operate();
        Switch switch2 = new Switch(toaster);
        switch2.operate();

    }
    interface Switchable {
        void turnOn();
    }

    private static class LightBulb implements Switchable {
        @Override
        public void turnOn() {
            System.out.println("Light bulb is now turned on");
        }
    }
    private static class Toaster implements Switchable {
        @Override
        public void turnOn() {
            System.out.println("The Toaster is ready for your bread");
        }
    }

    private static class Switch {
        private Switchable device;

        public Switch(Switchable device) {
            this.device = device;
        }

        public void operate() {
            device.turnOn();
        }
    }
}
