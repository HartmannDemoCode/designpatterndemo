package dk.ek.exercises.solid.solutions;

public class ISPsolution {
    public static void main(String[] args) {

    }

    interface Workable {
        void work();
    }

    interface Eatable {
        void eat();
    }

    class Human implements Workable, Eatable {
        @Override
        public void work() {
            System.out.println("I am working and getting tired ...");
        }

        @Override
        public void eat() {
            System.out.println("I am eating ...");
        }
    }

    class Robot implements Workable {
        @Override
        public void work() {
            System.out.println("I am doing some work with my robot arm ...");
        }
    }
}
